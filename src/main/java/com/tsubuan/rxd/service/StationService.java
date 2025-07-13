package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.model.SelectOption;
import com.tsubuan.rxd.model.Station;
import com.tsubuan.rxd.repository.StationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StationService {
  private final StationRepository stationRepository;

  @Cacheable("stations")
  public List<Station> getAll() {
    return stationRepository.findAll();
  }

  public Station getById(Long id) {
    return stationRepository.findById(id).orElseThrow();
  }

  @Cacheable(cacheNames = "stationByCode")
  public Station getByCode(String stationCode) {
    return stationRepository.findByCode(stationCode).orElseThrow();
  }

  public List<Station> getByAreaCode(String areaCode) {
    Long areaId = Long.parseLong(areaCode.substring(2));
    return stationRepository.findByAreaId(areaId);
  }

  @Cacheable(cacheNames = "stationOptions")
  public List<SelectOption> getStationOptions() {
    return getAll().stream().map(s -> new SelectOption(s.getName(), s.getCode())).toList();
  }
}
