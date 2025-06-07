package com.tsubuan.rxd.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Station;

public interface StationRepository extends JpaRepository<Station, Long> {
  Optional<Station> findByCode(String code);
}
