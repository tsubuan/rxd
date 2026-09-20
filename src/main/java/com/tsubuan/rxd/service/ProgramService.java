package com.tsubuan.rxd.service;

import java.io.File;
import java.text.Normalizer;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jsoup.Jsoup;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import com.tsubuan.rxd.config.AppProperties;
import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.ProgramForm;
import com.tsubuan.rxd.form.SearchForm;
import com.tsubuan.rxd.model.Channel;
import com.tsubuan.rxd.model.EventColor;
import com.tsubuan.rxd.model.EventPayload;
import com.tsubuan.rxd.model.JobInfo;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.ScheduleEvent;
import com.tsubuan.rxd.model.Station;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.radiko.RadikoProgram;
import com.tsubuan.rxd.radiko.RadikoResponse;
import com.tsubuan.rxd.radiko.RadikoSearchData;
import com.tsubuan.rxd.radiko.RadikoSearchResponse;
import com.tsubuan.rxd.radiko.RadikoTag;
import com.tsubuan.rxd.repository.AreaRepository;
import com.tsubuan.rxd.repository.ChannelRepository;
import com.tsubuan.rxd.repository.ProgramRepository;
import com.tsubuan.rxd.specification.ProgramSpecification;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProgramService {
  private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
  private static final DateTimeFormatter JOB_DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmm");

  private final AppProperties appProperties;

  private final ProgramRepository programRepository;
  private final AreaRepository areaRepository;
  private final ArtistService artistService;
  private final StationService stationService;
  private final TemplateService templateService;
  private final ChannelRepository channelRepository;
  private final MediaService mediaService;
  private final ProgramSpecification programSpecification;

  private final RestClient restClient;

  public List<Program> findAll(Optional<String> from, Optional<String> to, Optional<String> stationCode, Optional<String> keyword, Optional<Boolean> scheduledOnly) {
    return programRepository.findAll(
      programSpecification.buildFindAllSpecification(from, to, stationCode, keyword, scheduledOnly),
      Sort.by(Sort.Direction.ASC, Program::getDateTime)
    );
  }

  public List<Program> findByRadioDate(String from, String to) {
    LocalDate start = LocalDate.parse(from, DateTimeFormatter.BASIC_ISO_DATE);
    LocalDate end = LocalDate.parse(to, DateTimeFormatter.BASIC_ISO_DATE);
    return programRepository.findByRadioDateBetweenOrderByDateTime(start, end);
  }

  public Program getOne(Long id) {
    return programRepository.findById(id).orElseThrow(() -> new NotFoundException("No Programs exists: " + id));
  }

  public int fetchProgram(String date) {
    return areaRepository.findByChecked(true).stream()
        .mapToInt(area -> fetchRadiko(date, area.getCode()))
        .sum();
  }

  @Transactional
  public void delete(Long id) {
    programRepository.deleteById(id);
  }

  @Transactional
  public int fetchRadiko(String date, String area) {
    List<Program> programs = fetchPrograms(date, area);
    for (Program program : programs) {
      if (program != null) {
        programRepository.save(program);
      }
    }
    return programs.size();
  }

  @Transactional
  public Program updateProgram(ProgramForm form, Long id) {
    return programRepository.findById(id).map(program -> {
      if (!program.getDateTime().equals(form.getDateTime()) && program.getContentLength() > 0) {
        program.setContentLength(0L);
      }
      program.setCode(form.getCode());
      program.setTitle(form.getTitle());
      program.setArtists(form.getArtists());
      program.setDateTime(form.getDateTime());
      program.setDuration(form.getDuration());
      program.setArtwork(form.getArtwork());
      program.setDescription(form.getDescription());
      program.setInfo(form.getInfo());
      program.setTags(form.getTags());
      program.setStation(stationService.getByCode(form.getStationCode()));
      return programRepository.save(program);
    }).orElseThrow(() -> new NotFoundException("No programs exists: " + id));
  }

  @Transactional
  public Program updateProgramCode(final Long id, String code) {
    return programRepository.findById(id).map(program -> {
      program.setCode(code);
      return programRepository.save(program);
    }).orElseThrow(() -> new NotFoundException("No programs exists: " + id));
  }

  public Template createTemplateFromProgram(final Long id) {
    return programRepository.findById(id).map(program -> Template.builder()
        .code("")
        .title(program.getTitle())
        .artists(program.getArtists())
        .station(program.getStation())
        .artwork(program.getArtwork())
        .startTime(program.getDateTime().toLocalTime())
        .dayOfWeek(program.getDateTime().getDayOfWeek())
        .autoImport(false)
        .build()).orElseThrow(() -> new NotFoundException("No programs exists: " + id));
  }

  public List<JobInfo> getProgramsForDownload() {
    return programRepository.findByContentLength(0L).stream()
      .filter(this::isDownloadable)
      .map(this::toJobInfo)
      .toList();
  }

  public JobInfo getScheduledPrograms(String stationCode, String datetime) {
    return programRepository.findByStationCodeAndDateTime(stationCode, LocalDateTime.parse(datetime, JOB_DATETIME_FORMATTER)).stream()
      .filter(p -> p.getContentLength() == 0L)
      .map(this::toJobInfo)
      .findFirst()
      .orElse(null);
  }

  @Transactional
  public long scanDownloaded(String code) {
    Channel channel = channelRepository.findByCode(code).orElseThrow();
    return programRepository.findByContentLength(0L).stream()
      .map(program -> {
        File mediaFile = mediaService.getMediaFile(channel, program);
        if (mediaFile.canRead()) {
          program.setContentLength(mediaFile.length());
          return programRepository.save(program);
        }
        return null;
      })
      .filter(Objects::nonNull)
      .count();
  }

  @Transactional
  public void updateTemplateCode(Template template) {
    LocalDate fromDate = LocalDateTime.now().minusHours(5L).minusDays(7L).toLocalDate();
    programRepository.findByRadioDateGreaterThan(fromDate).stream()
      .filter(p -> matches(p, template))
      .forEach(p -> {
        p.setTemplateCode(template.getCode());
        if (p.getCode() == null) {
          p.setCode(template.getCode());
        }
        programRepository.save(p);
      });
  }

  public List<LocalDate> getFetchedDates() {
    LocalDate startDate = LocalDateTime.now().minusHours(5L).minusDays(7L).toLocalDate();
    LocalDate endDate = LocalDateTime.now().minusHours(5L).plusDays(6L).toLocalDate();
    return programRepository.findFetchedDateBetween(startDate, endDate);
  }

  @Transactional
  public void importSingleProgram(String stationCode, LocalDateTime dateTime) {
    Program program = fetchProgram(stationCode, dateTime);
    if (program == null) {
      throw new NotFoundException("No program found for " + stationCode + " at " + dateTime);
    }
    if (program.getId() != null) {
      throw new IllegalStateException("Program already exists: " + program.getId());
    }
    programRepository.save(program);
  }

  private List<Program> fetchPrograms(String date, String area) {
    RadikoResponse radikoResponse = restClient.get()
      .uri(appProperties.getApiUrl() + "/program/date/{date}/{area}.xml", date, area)
      .retrieve()
      .body(RadikoResponse.class);

    if (radikoResponse != null) {
      return radikoResponse.getStations().stream()
        .map(station -> {
          return station.getRadikoPrograms().getPrograms().stream()
            .filter(this::hasMinimalDurations)
            .filter(this::containsFeaturedArtists)
            .map(radiko -> toProgram(radiko, stationService.getByCode(station.getId()), false))
            ;
        })
        .flatMap(Function.identity())
        .sorted(Comparator.comparing(Program::getDateTime))
        .toList();
    }

    return Collections.emptyList();
  }

  private Program fetchProgram(String stationCode, LocalDateTime dateTime) {
    String radioDate = dateTime.minusHours(5L).toLocalDate().format(DateTimeFormatter.BASIC_ISO_DATE);
    RadikoResponse radikoResponse = restClient.get()
      .uri(appProperties.getApiUrl() + "/program/station/date/{date}/{stationCode}.xml", radioDate, stationCode)
      .retrieve()
      .body(RadikoResponse.class);

    if (radikoResponse != null) {
      Station station = stationService.getByCode(stationCode);
      String fromTime = dateTime.format(DATE_TIME_FORMATTER);
      return radikoResponse.getStations().getFirst().getRadikoPrograms().getPrograms().stream()
        .filter(radiko -> radiko.getFt().equals(fromTime))
        .map(radiko -> toProgram(radiko, station, true))
        .findFirst()
        .orElse(null);
    }
    return null;
  }

  public List<Program> searchPrograms(SearchForm form) {
    var uriComponents = UriComponentsBuilder.fromUriString(appProperties.getApiUrl() + "/api/program/search")
        .queryParam("key", form.getKeyword())
        .queryParamIfPresent("filter", Optional.ofNullable(form.getFilter()))
        .queryParamIfPresent("region_id", Optional.ofNullable(form.getRegion()))
        .queryParamIfPresent("area_id", Optional.ofNullable(form.getArea()))
        .encode()
        .build();

    RadikoSearchResponse searchResponse = restClient.get()
      .uri(uriComponents.toUri())
      .accept(MediaType.APPLICATION_JSON)
      .header("X-Radiko-App", "pc_html5")
      .header("X-Radiko-App-Version", "0.0.1")
      .header("X-Radiko-User", "dummy_user")
      .header("X-Radiko-Device", "pc")
      .retrieve()
      .body(RadikoSearchResponse.class);

      if (searchResponse != null) {
        return searchResponse.getData().stream()
          .map(this::toProgram)
          .sorted(Comparator.comparing(Program::getDateTime))
          .toList();
      }
    return Collections.emptyList();
  }

  public List<ScheduleEvent> getScheduleEvents(LocalDate start, LocalDate end) {
    return programRepository.findByRadioDateBetweenOrderByDateTime(start, end).stream()
      .filter(p -> p.getCode() != null)
      .map(this::toScheduleEvent)
      .toList();
  }

  private boolean matches(Program program, Template template) {
    return template.getStation().getCode().equals(program.getStation().getCode())
      && (template.getTitlePattern().isEmpty() || Pattern.compile(template.getTitlePattern()).matcher(program.getTitle()).find())
      && (template.getArtists().isEmpty() || template.getArtists().stream().anyMatch(name -> program.getArtists().contains(name)))
      && (template.getDayOfWeek() == null || template.getDayOfWeek().equals(program.getDateTime().getDayOfWeek()))
      && (template.getStartTime() == null || template.getStartTime().equals(program.getDateTime().toLocalTime()))
      ;
  }

  private Program toProgram(final RadikoProgram radiko, Station station, boolean importDefault) {
    var fromDateTime = LocalDateTime.parse(radiko.getFt(), DATE_TIME_FORMATTER);
    var templates = templateService.getAutoImportable();
    var performers = normalize(radiko.getPfm());
    var program = programRepository.findByStationIdAndDateTime(station.getId(), fromDateTime).orElseGet(Program::new);
    program.setProgId(radiko.getId());
    program.setStation(station);
    program.setTitle(normalize(radiko.getTitle()));
    program.setPerformers(performers);
    program.setArtwork(radiko.getImg());
    program.setDateTime(fromDateTime);
    program.setRadioDate(fromDateTime.minusHours(5L).toLocalDate());
    program.setDuration(Integer.parseInt(radiko.getDur()) / 60);
    program.setUrl(radiko.getUrl());
    program.setDescription(stripHtml(radiko.getDesc()));
    program.setInfo(stripHtml(radiko.getInfo()));
    program.setArtists(artistService.getFeaturedArtists(performers));
    program.setTags(radiko.getTags().stream().map(RadikoTag::getName).toList());

    var templateCode = matchTemplate(program, templates);
    program.setTemplateCode(templateCode);
    if (program.getCode() == null) {
      program.setCode(templateCode);
    }

    if (importDefault && program.getCode() == null) {
      program.setCode(station.getCode());
    }

    if (program.getArtists().isEmpty()) {
      program.setArtists(artistService.getFeaturedArtists(program.getDescription() + program.getInfo()));
    }
    if (program.getArtists().isEmpty()) {
      program.setArtists(Stream.of(performers.split("[、,]")).map(String::trim).filter(s -> !s.isEmpty()).toList());
    }

    return program;
  }

  private Program toProgram(final RadikoSearchData radiko) {
    var performers = normalize(radiko.getPerformer());
    var templates = templateService.getAutoImportable();
    var station = stationService.getByCode(radiko.getStationId());
    var program = programRepository.findByStationIdAndDateTime(station.getId(), radiko.getStartTime()).orElseGet(Program::new);
    program.setStation(station);
    program.setTitle(normalize(radiko.getTitle()));
    program.setPerformers(performers);
    program.setArtwork(radiko.getImg());
    program.setDateTime(radiko.getStartTime());
    program.setRadioDate(radiko.getStartTime().minusHours(5L).toLocalDate());
    program.setDuration((int) Duration.between(radiko.getStartTime(), radiko.getEndTime()).toMinutes());
    program.setUrl(radiko.getProgramUrl());
    program.setDescription(stripHtml(radiko.getDescription()));
    program.setInfo(stripHtml(radiko.getInfo()));
    program.setArtists(artistService.getFeaturedArtists(performers));
    program.setTags(Collections.emptyList());

    String templateCode = matchTemplate(program, templates);
    program.setTemplateCode(templateCode);
    if (program.getCode() == null) {
      program.setCode(templateCode != null ? templateCode : station.getCode());
    }

    if (program.getArtists().isEmpty()) {
      program.setArtists(artistService.getFeaturedArtists(program.getDescription() + program.getInfo()));
    }
    if (program.getArtists().isEmpty()) {
      program.setArtists(Stream.of(performers.split("[、,]")).map(String::trim).filter(s -> !s.isEmpty()).toList());
    }

    return program;
  }

  private String matchTemplate(Program program, List<Template> templates) {
    return templates.stream()
      .filter(template -> matches(program, template))
      .map(Template::getCode)
      .findFirst()
      .orElse(null);
  }

  private boolean containsFeaturedArtists(final RadikoProgram program) {
    String contents = Stream.of(program.getTitle(), program.getPfm(), program.getDesc(), program.getInfo())
        .map(this::normalize)
        .collect(Collectors.joining("\n"));
    return artistService.getArtistsPattern().matcher(contents).find();
  }

  private boolean hasMinimalDurations(final RadikoProgram program) {
    try {
      int duration = Integer.parseInt(program.getDur());
      return duration >= appProperties.getMinDuration();
    } catch (NumberFormatException e) {
      return true;
    }
  }

  private String normalize(final String src) {
    return Normalizer.normalize(src, Normalizer.Form.NFKC).replace("’", "'").replace("~", "～");
  }

  private String stripHtml(final String src) {
    return normalize(Jsoup.parse(src).text());
  }

  private boolean isDownloadable(Program program) {
    return program.getCode() != null
      && !appProperties.getRealtimeOnly().contains(program.getStation().getCode())
      && program.getDateTime().isAfter(LocalDateTime.now().minusDays(7L))
      && LocalDateTime.now().isAfter(program.getDateTime().plusMinutes(program.getDuration()));
  }

  private JobInfo toJobInfo(Program program) {
    return new JobInfo(program.getCode(), program.getStation().getCode(), program.getDateTime().format(JOB_DATETIME_FORMATTER), program.getDuration());
  }

  private ScheduleEvent toScheduleEvent(Program program) {
    EventPayload payload = EventPayload.builder()
      .code(program.getCode())
      .artists(program.getArtists())
      .description(program.getDescription())
      .build();
    return ScheduleEvent.builder()
      .id(program.getId())
      .title(program.getTitle())
      .start(program.getDateTime())
      .end(program.getDateTime().plusMinutes(program.getDuration()))
      .color(toEventColor(program).getColor())
      .payload(payload)
      .build();
  }

  private EventColor toEventColor(Program program) {
    LocalDateTime currentTime = LocalDateTime.now();
    LocalDateTime endTime = program.getDateTime().plusMinutes(program.getDuration());
    if (program.getCode() != null) {
      // スケジュール済み
      if (program.isDownloaded()) {
        // 保存済み
        return EventColor.DOWNLOADED;
      }
      if (endTime.isBefore(currentTime)) {
        return EventColor.MISSED;
      }
      return EventColor.SCHEDULED;
    }

    // 未スケジュール
    if (endTime.isBefore(currentTime)) {
      return EventColor.OTHER;
    }
    return EventColor.UNSCHEDULED;
  }
}
