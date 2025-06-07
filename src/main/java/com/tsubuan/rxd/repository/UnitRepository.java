package com.tsubuan.rxd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Unit;

public interface UnitRepository extends JpaRepository<Unit, Long> {
  List<Unit> findByChecked(boolean checked);
}
