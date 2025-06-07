package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

  @RequestMapping("/unit/options")
  public List<SelectOption> getSelectOptions() {
    return unitService.findAll().stream().map(u -> new SelectOption(u.getName(), u.getCode())).toList();
  }
}
