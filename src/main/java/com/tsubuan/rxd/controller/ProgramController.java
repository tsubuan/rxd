package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.ProgramForm;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.SearchFilter;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.service.ProgramService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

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
  public @ResponseBody List<Program> getAll(@RequestParam("fd") Optional<String> from, @RequestParam("td") Optional<String> to, @RequestParam("st") Optional<String> station, @RequestParam("kw") Optional<String> keyword) {
    return programService.findAll(from, to, station, keyword);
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

  @GetMapping("/program/search")
  public @ResponseBody List<Program> search(@RequestParam("kw") String keyword, @RequestParam(value = "filter", defaultValue = "ALL") SearchFilter filter) {
    return programService.searchPrograms(keyword, filter.getValue());
  }

  @PostMapping("/program/import/{code}/{datetime:[0-9]{14}}")
  public void importProgram(@PathVariable String code, @PathVariable String datetime) {
    programService.importSingleProgram(code, LocalDateTime.parse(datetime, DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
  }
}
