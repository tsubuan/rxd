package com.tsubuan.rxd.service;

import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jsoup.Jsoup;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriTemplate;

import com.tsubuan.rxd.config.AppProperties;
import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.RadikoForm;
import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.Radiko;
import com.tsubuan.rxd.model.Station;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.model.Unit;
import com.tsubuan.rxd.radiko.RadikoProgram;
import com.tsubuan.rxd.radiko.RadikoResponse;
import com.tsubuan.rxd.radiko.RadikoTag;
import com.tsubuan.rxd.repository.AreaRepository;
import com.tsubuan.rxd.repository.RadikoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class RadikoService {

  private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
  private final AppProperties appProperties;

  private final RadikoRepository radikoRepository;

  private final AreaRepository areaRepository;
  private final ArtistService artistService;
  private final StationService stationService;
  private final TemplateService templateService;
  private final ProgramService programService;
  private final UnitService unitService;

  private Pattern artistsPattern;

  public List<Radiko> getAll() {
    List<Template> templates = templateService.getAutoImportable();
    return radikoRepository.findAll().stream()
      .map(radiko -> matchTemplate(radiko, templates))
      .sorted(Comparator.comparing(Radiko::getDateTime)).toList();
  }

  public List<Radiko> getAllOfToday() {
    List<Template> templates = templateService.getAutoImportable();
    return radikoRepository.findByRadioDate(LocalDateTime.now().minusHours(5).toLocalDate()).stream()
      .map(radiko -> matchTemplate(radiko, templates))
      .sorted(Comparator.comparing(Radiko::getDateTime)).toList();
  }

  public Radiko getOne(Long id) {
    List<Template> templates = templateService.getAutoImportable();
    return radikoRepository.findById(id)
      .map(radiko -> matchTemplate(radiko, templates))
      .orElseThrow();
  }

  public int fetchRadiko(String date) {
    return areaRepository.findByChecked(true).stream()
        .mapToInt(area -> fetchRadiko(date, area.getCode()))
        .sum();
  }

  @Transactional
  public int fetchRadiko(String date, String area) {
    List<Radiko> programs = fetchPrograms(date, area);
    for (Radiko radiko : programs) {
      radikoRepository.findByProgId(radiko.getProgId()).ifPresent(r -> radiko.setId(r.getId()));
      radikoRepository.save(radiko);
    }
    return programs.size();
  }

  @Transactional
  public Radiko updateRadiko(RadikoForm form, Long id) {
    return radikoRepository.findById(id).map(radiko -> {
      radiko.setTitle(form.getTitle());
      radiko.setArtists(form.getArtists());
      radiko.setDateTime(form.getDateTime());
      radiko.setDuration(form.getDuration());
      radiko.setArtwork(form.getArtwork());
      radiko.setDescription(form.getDescription());
      radiko.setInfo(form.getInfo());
      radiko.setTags(form.getTags());
      radiko.setStation(stationService.getByCode(form.getStationCode()));
      return radikoRepository.save(radiko);
    }).orElseThrow(() -> new NotFoundException("No radiko exists: " + id));
  }

  public Template createTemplateFromRadiko(final Long id) {
    return radikoRepository.findById(id).map(radiko -> Template.builder()
        .code("")
        .title(radiko.getTitle())
        .artists(radiko.getArtists())
        .station(radiko.getStation())
        .artwork(radiko.getArtwork())
        .startTime(radiko.getDateTime().toLocalTime())
        .dayOfWeek(radiko.getDateTime().getDayOfWeek())
        .autoImport(false)
        .build()).orElseThrow(() -> new NotFoundException("No radiko exists: " + id));
  }

  public Program createProgramFromRadiko(final Long id) {
    return radikoRepository.findById(id).map(radiko ->
      Program.builder()
        .code(radiko.getStation().getCode())
        .title(radiko.getTitle())
        .artists(radiko.getPerformers())
        .station(radiko.getStation())
        .radioDate(radiko.getRadioDate())
        .dateTime(radiko.getDateTime())
        .duration(radiko.getDuration())
        .artwork(radiko.getArtwork())
        .description(radiko.getDescription())
        .info(radiko.getInfo())
        .radiko(radiko)
        .length(0L)
        .build()
    ).orElseThrow();
  }

  private List<Radiko> fetchPrograms(String date, String area) {
    var uriTemplate = new UriTemplate(appProperties.getApiUrl() + "/program/date/{date}/{area}.xml");
    var uri = uriTemplate.expand(date, area);
    var requestEntity = RequestEntity.get(uri).accept(MediaType.APPLICATION_XML).build();
    var restTemplate = new RestTemplate();
    ResponseEntity<RadikoResponse> response = restTemplate.exchange(requestEntity, RadikoResponse.class);
    if (response.getStatusCode().is2xxSuccessful()) {
      RadikoResponse radikoResponse = response.getBody();
      if (radikoResponse != null) {
        List<Radiko> records = new ArrayList<>();
        radikoResponse.getStations().stream().forEach(station -> {
          List<Radiko> r = station.getRadikoPrograms().getPrograms().stream()
              .filter(this::containsFeaturedArtists)
              .map(p -> toRadiko(p, stationService.getByCode(station.getId())))
              .toList();
          records.addAll(r);
        });
        return records;
      }
    }
    return Collections.emptyList();
  }

  public List<Program> autoImport() {
    return findImportable().stream()
      .map(program -> programService.save(program))
      .toList();
  }

  public List<Program> findImportable() {
    LocalDateTime fromDateTime = LocalDateTime.now().minusDays(7);
    List<Template> templates = templateService.getAutoImportable();
    return radikoRepository.findByImportable(fromDateTime).stream()
        .map(radiko -> matchProgram(radiko, templates))
        .filter(Objects::nonNull)
        .toList();
  }

  private Program matchProgram(Radiko radiko, List<Template> templates) {
    return templates.stream()
        .filter(template -> template.getStation().equals(radiko.getStation()))
        .filter(template -> matches(radiko, template))
        .findFirst()
        .map(template -> Program.builder()
            .code(template.getCode())
            .title(radiko.getTitle())
            .artists(getArtists(radiko))
            .artwork(radiko.getArtwork())
            .dateTime(radiko.getDateTime())
            .duration(radiko.getDuration())
            .radioDate(radiko.getRadioDate())
            .description(radiko.getDescription())
            .info(radiko.getInfo())
            .station(radiko.getStation())
            .length(0L)
            .radiko(radiko)
            .template(template)
            .build())
        .orElse(null);
  }
  
  private String getArtists(Radiko radiko) {
    if (radiko.getArtists() != null) {
      return radiko.getArtists().stream().collect(Collectors.joining(" "));
    }
    return radiko.getPerformers();
  }

  private Radiko matchTemplate(Radiko radiko, List<Template> templates) {
    return templates.stream()
      .filter(template -> matches(radiko, template))
      .findFirst()
      .map(template -> {
        radiko.setTemplateCode(template.getCode());
        return radiko;
      }).orElse(radiko);
  }

  private boolean matches(Radiko radiko, Template template) {
    return
      template.getStation().getCode().equals(radiko.getStation().getCode())
      && radiko.getTitle().contains(template.getTitle())
      && (template.getArtists().isEmpty() || template.getArtists().stream().anyMatch(name -> radiko.getArtists().contains(name)))
      && (template.getDayOfWeek() == null || template.getDayOfWeek().equals(radiko.getDateTime().getDayOfWeek()))
      && (template.getStartTime() == null || template.getStartTime().equals(radiko.getDateTime().toLocalTime()))
      ;
  }

  private Radiko toRadiko(final RadikoProgram program, Station station) {
    LocalDateTime fromDateTime = LocalDateTime.parse(program.getFt(), DATE_TIME_FORMATTER);
    var performers = normalize(program.getPfm());
    var artists = getFeaturedArtists(performers);
    var radiko = Radiko.builder()
        .progId(program.getId())
        .station(station)
        .title(normalize(program.getTitle()))
        .performers(performers)
        .artists(artists.stream().map(Artist::getName).toList())
        .artwork(program.getImg())
        .dateTime(fromDateTime)
        .radioDate(fromDateTime.minusHours(5L).toLocalDate())
        .duration(Integer.parseInt(program.getDur()) / 60)
        .url(program.getUrl())
        .description(stripHtml(program.getDesc()))
        .info(stripHtml(program.getInfo()))
        .tags(program.getTags().stream().map(RadikoTag::getName).toList())
        .build();
    artists.stream()
      .filter(Artist::isNeedFix)
      .forEach(artist -> {
        String defixedName = defixedName(artist);
        radiko.setTitle(radiko.getTitle().replaceAll(defixedName, artist.getName()));
        radiko.setPerformers(radiko.getPerformers().replaceAll(defixedName, artist.getName()));
        radiko.setDescription(radiko.getDescription().replaceAll(defixedName, artist.getName()));
    });
    return radiko;
  }

  private List<Artist> getFeaturedArtists(final String performers) {
    if (performers != null) {
      return artistService.getAll().stream()
        .filter(artist -> performers.contains(defixedName(artist)))
        .toList();
    }
    return Collections.emptyList();
  }

  private boolean containsFeaturedArtists(final RadikoProgram program) {
    String contents = Stream.of(program.getTitle(), program.getPfm(), program.getDesc(), program.getInfo())
        .map(this::normalize)
        .collect(Collectors.joining("\n"));
    return getArtistsPattern().matcher(contents).find();
  }

  private Pattern getArtistsPattern() {
    if (artistsPattern == null) {
      String artistsRegex = artistService.getAll().stream()
          .filter(Artist::isChecked)
          .map(this::defixedName)
          .collect(Collectors.joining("|"));
      String unitRegex = unitService.getCheckedUnits().stream().map(Unit::getName).collect(Collectors.joining("|"));
      artistsPattern = Pattern.compile(String.join("|", artistsRegex, unitRegex));
    }
    return artistsPattern;
  }

  private String normalize(final String src) {
    return Normalizer.normalize(src, Normalizer.Form.NFKC).replace("’", "'").replace("~", "～");
  }

  private String stripHtml(final String src) {
    return normalize(Jsoup.parse(src).text());
  }


  private String defixedName(Artist artist) {
    if (artist.isNeedFix()) {
      return artist.getName().replaceAll("﨑", "崎");
    }
    return artist.getName();
  }
}
