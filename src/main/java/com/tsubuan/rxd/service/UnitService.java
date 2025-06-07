package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.model.Unit;
import com.tsubuan.rxd.repository.UnitRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UnitService {
  private final UnitRepository unitRepository;

  @Cacheable("units")
  public List<Unit> findAll() {
    return unitRepository.findAll();
  }

  public List<Unit> getCheckedUnits() {
    return unitRepository.findByChecked(true);
  }
}
