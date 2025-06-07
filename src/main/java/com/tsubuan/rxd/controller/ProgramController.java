package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.ProgramForm;
import com.tsubuan.rxd.model.JobInfo;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.service.ProgramService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProgramController {
  private final ProgramService programService;

  @GetMapping("/program")
  public List<Program> getAll() {
      return programService.getAll();
  }

  @GetMapping("/program/{id:[0-9]+}")
  public Program getOne(@PathVariable Long id) {
    return programService.getOne(id);
  }

  @PostMapping("/program")
  public @ResponseBody Program saveProgram(@RequestBody @Valid ProgramForm form) {
    return programService.save(form);
  }

  @PutMapping("/program/{id}")
  public @ResponseBody Program updateProgram(@RequestBody @Valid ProgramForm form, @PathVariable Long id) {
    return programService.update(form, id);
  }

  @DeleteMapping("/program/{id}")
  public void deleteProgram(@PathVariable Long id) {
    programService.delete(id);
  }
  
  @GetMapping("/program/today")
  public List<Program> getAllofToday() {
    return programService.getAllOfToday();
  }
  
  @GetMapping("/program/jobs")
  public @ResponseBody List<JobInfo> getDownloadablePrograms() {
    return programService.getProgramsForDownload();
  }

  @GetMapping("/program/scan/{code}")
  public @ResponseBody List<Program> scanDownloaded(@PathVariable String code) {
    return programService.scanDownloaded(code);
  }

  @GetMapping("/program/scan")
  public @ResponseBody List<Program> scanDownloaded() {
    return programService.scanDownloaded("radiko");
  }

  @GetMapping("/program/schedule/{code}/{datetime}")
  public @ResponseBody JobInfo getScheduled(@PathVariable String code, @PathVariable String datetime) {
    return programService.getScheduled(code, datetime);
  }
}
