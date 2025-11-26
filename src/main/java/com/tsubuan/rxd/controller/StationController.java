package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.SelectOption;
import com.tsubuan.rxd.model.Station;
import com.tsubuan.rxd.service.StationService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class StationController {
  private final StationService stationService;

  @GetMapping("/station")
  public @ResponseBody List<Station> getAll() {
    return stationService.getAll();
  }

  @GetMapping("/station/{id:[0-9]+}")
  public Station getById(@PathVariable @NonNull Long id) {
    return stationService.getById(id);
  }

  @GetMapping("/station/{areaCode:JP[0-9]{2}}")
  public List<Station> getByCode(@PathVariable String areaCode) {
    return stationService.getByAreaCode(areaCode);
  }

  @GetMapping("/station/options")
  public List<SelectOption> getSelectOptions() {
    return stationService.getStationOptions();
  }

  @PutMapping("/station/{id}/{rating:[0-5]}")
  public void updateRating(@PathVariable @NonNull Long id, @PathVariable Integer rating) {
    stationService.updateRating(id, rating);
  }
}
