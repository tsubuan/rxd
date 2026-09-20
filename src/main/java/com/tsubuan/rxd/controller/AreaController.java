package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.Area;
import com.tsubuan.rxd.service.AreaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api/area")
@RequiredArgsConstructor
public class AreaController {
  private final AreaService areaService;

  @GetMapping
  public List<Area> getAll() {
    return areaService.getAll();
  }

  @GetMapping("/{regionId}")
  public List<Area> getByRegion(@PathVariable Long regionId) {
    return areaService.getByRegionId(regionId);
  }

  @PutMapping("/{id}/{checked}")
  public boolean updateChecked(@PathVariable Long id, @PathVariable boolean checked) {
    return areaService.updateChecked(id, checked);
  }
}
