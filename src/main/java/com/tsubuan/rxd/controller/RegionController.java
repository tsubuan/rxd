package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.meta.MetaRegion;
import com.tsubuan.rxd.service.RegionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class RegionController {
  private final RegionService regionService;

  @GetMapping("/region")
  public List<MetaRegion> getAll() {
    return regionService.getAllRegions();
  }
}
