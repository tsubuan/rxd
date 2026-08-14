package com.tsubuan.rxd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Artist;
import com.tsubuan.rxd.model.Unit;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
  List<Artist> findByChecked(boolean checked);

  List<Artist> findByBirthdayIsNotNull();

  List<Artist> findByCode(String code);

  List<Artist> findByUnitOrderBySortOrder(Unit unit);
}
