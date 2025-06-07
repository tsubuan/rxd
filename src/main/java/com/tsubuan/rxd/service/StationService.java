package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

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

  @Cacheable(cacheNames = "stationByCode")
  public Station getByCode(String stationCode) {
    return stationRepository.findByCode(stationCode).orElseThrow();
  }
}
