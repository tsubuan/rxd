package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.SelectOption;
import com.tsubuan.rxd.model.Station;
import com.tsubuan.rxd.repository.StationRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class StationController {
  private final StationRepository stationRepository;

  @GetMapping("/station")
  public @ResponseBody List<Station> getAll() {
    return stationRepository.findAll();
  }

  @GetMapping("/station/{id:[0-9]+}")
  public Station getById(@PathVariable Long id) {
    return stationRepository.findById(id).orElseThrow();
  }

  @GetMapping("/station/code/{code}")
  public Station getByCode(@PathVariable String code) {
    return stationRepository.findByCode(code).orElseThrow();
  }

  @GetMapping("/station/options")
  public List<SelectOption> getSelectOptions() {
    return stationRepository.findAll().stream().map(s -> new SelectOption(s.getName(), s.getCode())).toList();
  }
}
