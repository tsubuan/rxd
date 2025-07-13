package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.RadikoForm;
import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.Radiko;
import com.tsubuan.rxd.model.Template;
import com.tsubuan.rxd.service.RadikoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class RadikoController {
  private final RadikoService radikoService;

  @GetMapping("/radiko")
  public @ResponseBody List<Radiko> getAll() {
    return radikoService.getAll();
  }

  @GetMapping("/radiko/today")
  public @ResponseBody List<Radiko> getAllOfToday() {
    return radikoService.getAllOfToday();
  }

  @GetMapping("/radiko/{id:[0-9]+}")
  public @ResponseBody Radiko getOne(@PathVariable Long id) {
    return radikoService.getOne(id);
  }

  @GetMapping("/radiko/fetch/{date}")
  public @ResponseBody int fetchRadiko(@PathVariable String date) {
    int count = radikoService.fetchRadiko(date);
    return count;
  }

  @GetMapping("/radiko/fetch/{date}/{area}")
  public @ResponseBody int fetchRadiko(@PathVariable String date, @PathVariable String area) {
    int count = radikoService.fetchRadiko(date, area);
    return count;
  }

  @PutMapping("/radiko/{id}")
  public @ResponseBody Radiko updateRadiko(@RequestBody @Valid RadikoForm form, @PathVariable Long id) {
    return radikoService.updateRadiko(form, id);
  }

  @DeleteMapping("/radiko/{id}")
  public void delete(@PathVariable Long id) {
    radikoService.delete(id);
  }

  @GetMapping("/radiko/template/{id}")
  public @ResponseBody Template createTemplate(@PathVariable Long id) {
    return radikoService.createTemplateFromRadiko(id);
  }

  @GetMapping("/radiko/program/{id}")
  public @ResponseBody Program createProgram(@PathVariable Long id) {
    return radikoService.createProgramFromRadiko(id);
  }

  @GetMapping("/radiko/import")
  public @ResponseBody List<Program> autoImport() {
    return radikoService.autoImport();
  }
}
