package com.tsubuan.rxd.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.JobInfo;
import com.tsubuan.rxd.service.BirthdayService;
import com.tsubuan.rxd.service.ProgramService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ApiController {
  private final ProgramService programService;
  private final BirthdayService birthdayService;

  @GetMapping("/jobs")
  public @ResponseBody List<JobInfo> getDownloadablePrograms() {
    return programService.getProgramsForDownload();
  }

  @GetMapping({"/scan", "/scan/{channel}"})
  public @ResponseBody long scanDownloaded(@PathVariable Optional<String> channel) {
    return programService.scanDownloaded(channel.orElse("radiko"));
  }
  
  @GetMapping("/schedule/{stationCode}/{datetime:[0-9]{12}}")
  public @ResponseBody JobInfo getScheduledPrograms(@PathVariable String stationCode, @PathVariable String datetime) {
    return programService.getScheduledPrograms(stationCode, datetime);
  }

  @GetMapping("/fetch/{date:[0-9]{8}}")
  public @ResponseBody int fetchRadiko(@PathVariable String date) {
    return programService.fetchProgram(date);
  }

  @GetMapping("/fetched")
  public @ResponseBody List<LocalDate> getFetchedDates() {
    return programService.getFetchedDates();
  }

  @GetMapping("/birthday.ics")
  public @ResponseBody String getBirthdayCalendar() {
    return birthdayService.getVCalendar();
  }
}
