package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
@RequestMapping(path = "/api/unit")
@RequiredArgsConstructor
public class UnitController {
  private final UnitService unitService;

  @RequestMapping
  public List<Unit> findAll() {
    return unitService.findAll();
  }

  @GetMapping("/{id:[0-9]+}")
  public Unit getOne(@PathVariable Long id) {
    return unitService.getOne(id);
  }

  @GetMapping("/{code:[^0-9].*}")
  public Unit getByCode(@PathVariable String code) {
    return unitService.getByCode(code);
  }

  @RequestMapping("/options")
  public List<SelectOption> getSelectOptions() {
    return unitService.findAll().stream().map(u -> new SelectOption(u.getName(), u.getCode())).toList();
  }

  @PostMapping
  public Unit newUnit(@RequestBody @Validated UnitForm form) {
    return unitService.newUnit(form);
  }

  @PutMapping("/{id}")
  public Unit update(@RequestBody @Validated UnitForm form, @PathVariable Long id) {
    return unitService.update(form, id);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    unitService.delete(id);
  }
}
