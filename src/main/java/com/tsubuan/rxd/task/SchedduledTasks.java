package com.tsubuan.rxd.task;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.tsubuan.rxd.service.ProgramService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class SchedduledTasks {
  private final ProgramService programService;

  @Scheduled(cron = "0 0 8 * * *") 
  public void fetchProgramTomorrow() {
    String tomorrow = LocalDate.now().plusDays(1).format(DateTimeFormatter.BASIC_ISO_DATE);
    programService.fetchProgram(tomorrow);
    log.info("Fetched program for tomorrow: {}", tomorrow);
  }

  @Scheduled(cron = "0 0 9 * * *") 
  public void fetchProgramFuture() {
    String future = LocalDate.now().plusDays(3).format(DateTimeFormatter.BASIC_ISO_DATE);
    programService.fetchProgram(future);
    log.info("Fetched program for future: {}", future);
  }
}
