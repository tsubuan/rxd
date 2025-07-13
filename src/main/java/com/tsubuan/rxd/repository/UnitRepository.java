package com.tsubuan.rxd.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Unit;

public interface UnitRepository extends JpaRepository<Unit, Long> {
  List<Unit> findByChecked(boolean checked);

  Optional<Unit> findByCode(String code);
}
