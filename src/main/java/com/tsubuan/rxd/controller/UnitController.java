package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.form.UnitForm;
import com.tsubuan.rxd.model.SelectOption;
import com.tsubuan.rxd.model.Unit;
import com.tsubuan.rxd.service.UnitService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class UnitController {
  private final UnitService unitService;

  @RequestMapping("/unit")
  public List<Unit> findAll() {
    return unitService.findAll();
  }

  @RequestMapping("/unit/{id}")
  public Unit getOne(@PathVariable @NonNull Long id) {
    return unitService.getOne(id);
  }

  @RequestMapping("/unit/options")
  public List<SelectOption> getSelectOptions() {
    return unitService.findAll().stream().map(u -> new SelectOption(u.getName(), u.getCode())).toList();
  }

  @PostMapping("/unit")
  public Unit newUnit(@RequestBody @Validated UnitForm form) {
    return unitService.newUnit(form);
  }

  @PutMapping("/unit/{id}")
  public Unit update(@RequestBody @Validated UnitForm form, @PathVariable @NonNull Long id) {
    return unitService.update(form, id);
  }

  @DeleteMapping("/unit/{id}")
  public void delete(@PathVariable @NonNull Long id) {
    unitService.delete(id);
  }
}
