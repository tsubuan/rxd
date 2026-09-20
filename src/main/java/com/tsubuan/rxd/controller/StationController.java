package com.tsubuan.rxd.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.SelectOption;
import com.tsubuan.rxd.model.Station;
import com.tsubuan.rxd.service.StationService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping(path = "/api/station")
@RequiredArgsConstructor
public class StationController {
  private final StationService stationService;

  @GetMapping
  public @ResponseBody List<Station> getAll() {
    return stationService.getAll();
  }

  @GetMapping("/{id:[0-9]+}")
  public Station getById(@PathVariable Long id) {
    return stationService.getById(id);
  }

  @GetMapping("/{areaCode:JP[0-9]{2}}")
  public List<Station> getByCode(@PathVariable String areaCode) {
    return stationService.getByAreaCode(areaCode);
  }

  @GetMapping("/options")
  public List<SelectOption> getSelectOptions() {
    return stationService.getStationOptions();
  }

  @PutMapping("/{id}/{rating:[0-5]}")
  public void updateRating(@PathVariable Long id, @PathVariable Integer rating) {
    stationService.updateRating(id, rating);
  }
}
