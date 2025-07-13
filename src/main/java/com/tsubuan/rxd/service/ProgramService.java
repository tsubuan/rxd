package com.tsubuan.rxd.service;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.form.ProgramForm;
import com.tsubuan.rxd.model.Channel;
import com.tsubuan.rxd.model.JobInfo;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.Radiko;
import com.tsubuan.rxd.repository.ChannelRepository;
import com.tsubuan.rxd.repository.ProgramRepository;
import com.tsubuan.rxd.repository.RadikoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProgramService {
  private final ProgramRepository programRepository;
  private final ChannelRepository channelRepository;
  private final RadikoRepository radikoRepository;
  private final StationService stationService;
  private final MediaService mediaService;

  private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmm");

  public List<Program> getAll() {
    return programRepository.findAll().stream().sorted(Comparator.comparing(Program::getDateTime)).toList();
  }

  public List<Program> getAllOfToday() {
    return programRepository.findByRadioDate(LocalDateTime.now().minusHours(5).toLocalDate()).stream()
      .sorted(Comparator.comparing(Program::getDateTime)).toList();
  }
  public Program getOne(Long id) {
    return programRepository.findById(id).orElseThrow();
  }

  public List<Program> getDownloadedPrograms(LocalDate fromDate) {
    return programRepository.findByRadioDateGreaterThanAndLengthGreaterThanOrderByDateTime(fromDate, 0L);
  }
  
  @Transactional
  public Program save(ProgramForm form) {
    Program program = toProgram(form);
    return programRepository.save(program);
  }

  @Transactional
  public Program save(Program program) {
    return programRepository.save(program);
  }

  @Transactional
  public Program update(ProgramForm form, Long id) {
    return programRepository.findById(id).map(program -> {
      program.setCode(form.getCode());
      program.setTitle(form.getTitle());
      program.setArtists(form.getArtists());
      program.setArtwork(form.getArtwork());
      program.setDateTime(form.getDateTime());
      program.setDuration(form.getDuration());
      program.setRadioDate(form.getDateTime().minusHours(5L).toLocalDate());
      program.setDescription(form.getDescription());
      program.setInfo(form.getInfo());
      program.setStation(stationService.getByCode(form.getStationCode()));
      return programRepository.save(program);
    }).orElseThrow(() -> new NotFoundException("No programs exists: " + id));
  }

  @Transactional
  public void delete(Long id) {
    programRepository.deleteById(id);
  }

  public List<JobInfo> getProgramsForDownload() {
    return programRepository.findByLength(0L).stream()
      .filter(this::isDownloadable)
      .map(this::toJobInfo)
      .toList();
  }

  public JobInfo getScheduled(String code, String datetime) {
    return programRepository.findByCodeAndDateTime(code, LocalDateTime.parse(datetime, DATE_TIME_FORMATTER)).stream()
      .filter(p -> p.getLength() == 0L)
      .map(this::toJobInfo)
      .findFirst()
      .orElse(null);
  }

  @Transactional
  public List<Program> scanDownloaded(String code) {
    Channel channel = channelRepository.findByCode(code).orElseThrow();
    return programRepository.findByLength(0L).stream()
      .map(program -> {
        File mediaFile = mediaService.getMediaFile(channel, program);
        if (mediaFile.canRead()) {
          program.setLength(mediaFile.length());
          return programRepository.save(program);
        }
        return null;
      })
      .filter(Objects::nonNull)
      .toList();
  }

  private Program toProgram(final ProgramForm form) {
    Radiko radiko = radikoRepository.findById(form.getRadikoId()).orElse(null);
    return Program.builder()
      .id(form.getId())
      .code(form.getCode())
      .title(form.getTitle())
      .artists(form.getArtists())
      .artwork(form.getArtwork())
      .dateTime(form.getDateTime())
      .duration(form.getDuration())
      .radioDate(form.getDateTime().minusHours(5L).toLocalDate())
      .description(form.getDescription())
      .info(form.getInfo())
      .radiko(radiko)
      .station(stationService.getByCode(form.getStationCode()))
      .length(0L)
      .build();
  }

  private boolean isDownloadable(Program program) {
    return LocalDateTime.now().isAfter(program.getDateTime().plusMinutes(program.getDuration()));
  }

  private JobInfo toJobInfo(Program program) {
    return new JobInfo(program.getCode(), program.getStation().getCode(), program.getDateTime().format(DATE_TIME_FORMATTER), program.getDuration());
  }
}
