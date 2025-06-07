package com.tsubuan.rxd.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.model.Region;
import com.tsubuan.rxd.repository.RegionRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class RegionController {
  private final RegionRepository regionRepository;

  @GetMapping("/region")
  public List<Region> getAll() {
    return regionRepository.findAll();
  }
}
