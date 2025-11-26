package com.tsubuan.rxd.service;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.model.Area;
import com.tsubuan.rxd.repository.AreaRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AreaService {
  private final AreaRepository areaRepository;

  public List<Area> getAll() {
    return areaRepository.findAll();
  }

  public List<Area> getByRegionId(long regionId) {
    return areaRepository.findByRegionId(regionId);
  }

  @Transactional
  public boolean updateChecked(@NonNull Long id, boolean checked) {
    return areaRepository.findById(id).map(area -> {
      area.setChecked(checked);
      areaRepository.save(area);
      return checked;
    }).orElseThrow(() -> new NotFoundException("No area exists: " + id));
  }
}
