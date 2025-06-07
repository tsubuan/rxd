package com.tsubuan.rxd.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Region;

public interface RegionRepository extends JpaRepository<Region, Long> {
  
}
