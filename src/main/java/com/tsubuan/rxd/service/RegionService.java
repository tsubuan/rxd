package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tsubuan.rxd.meta.MetaArea;
import com.tsubuan.rxd.meta.MetaRegion;
import com.tsubuan.rxd.repository.AreaRepository;
import com.tsubuan.rxd.repository.RegionRepository;
import com.tsubuan.rxd.repository.StationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegionService {
  private final AreaRepository areaRepository;
  private final RegionRepository regionRepository;
  private final StationRepository stationRepository;

  public List<MetaRegion> getAllRegions() {
    return regionRepository.findAll().stream().map(r ->
        new MetaRegion(r, areaRepository.findByRegionId(r.getId()).stream().map(a ->
          new MetaArea(a, stationRepository.findByAreaId(a.getId()))).toList()
        )).toList();
  }
}
