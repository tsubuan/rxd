package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.Area;
import com.tsubuan.rxd.service.AreaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class AreaController {
  private final AreaService areaService;

  @GetMapping("/area")
  public List<Area> getAll() {
    return areaService.getAll();
  }

  @GetMapping("/area/{regionId}")
  public List<Area> getByRegion(@PathVariable Long regionId) {
    return areaService.getByRegionId(regionId);
  }

  @PutMapping("/area/{id}/{checked}")
  public boolean updateChecked(@PathVariable @NonNull Long id, @PathVariable boolean checked) {
    return areaService.updateChecked(id, checked);
  }
}
