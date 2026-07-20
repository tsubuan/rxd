package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.ProgramForm;
import com.tsubuan.rxd.form.ProgramImportForm;
import com.tsubuan.rxd.form.SearchForm;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.ScheduleEvent;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.service.ProgramService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ProgramController {
  private final ProgramService programService;

  @GetMapping("/program")
  public @ResponseBody List<Program> getAll(
    @RequestParam("fd") Optional<String> from,
    @RequestParam("td") Optional<String> to,
    @RequestParam("st") Optional<String> station,
    @RequestParam("kw") Optional<String> keyword,
    @RequestParam("so") Optional<Boolean> scheduledOnly) {
    return programService.findAll(from, to, station, keyword, scheduledOnly);
  }

  @GetMapping("/program/{id}")
  public @ResponseBody Program getOne(@PathVariable Long id) {
    return programService.getOne(id);
  }

  @PutMapping("/program/{id}")
  public @ResponseBody Program updateProgram(@RequestBody @Valid ProgramForm form, @PathVariable Long id) {
    return programService.updateProgram(form, id);
  }

  @PutMapping("/program/{id}/{code}")
  public @ResponseBody Program updateProgramCode(@PathVariable Long id, @PathVariable String code) {
    return programService.updateProgramCode(id, code);
  }

  @DeleteMapping("/program/{id}")
  public void delete(@PathVariable Long id) {
    programService.delete(id);
  }

  @GetMapping("/program/template/{id}")
  public @ResponseBody Template createTemplate(@PathVariable Long id) {
    return programService.createTemplateFromProgram(id);
  }

  @PostMapping("/program/search")
  public @ResponseBody List<Program> search(@Validated @RequestBody SearchForm form) {
    return programService.searchPrograms(form);
  }

  @PostMapping("/program/import")
  public void importProgram(@RequestBody ProgramImportForm form) {
    programService.importSingleProgram(form.getStationCode(), form.getDateTime());
  }

  @GetMapping("/program/schedule/{start}/{end}")
  public @ResponseBody List<ScheduleEvent> schedule(@PathVariable LocalDate start, @PathVariable LocalDate end) {
    return programService.getScheduleEvents(start, end);
  }
}
