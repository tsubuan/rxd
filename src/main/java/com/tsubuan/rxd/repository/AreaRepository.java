package com.tsubuan.rxd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Area;

public interface AreaRepository extends JpaRepository<Area, Long> {
  List<Area> findByChecked(boolean checked);

  List<Area> findByRegionId(Long regionId);
}
