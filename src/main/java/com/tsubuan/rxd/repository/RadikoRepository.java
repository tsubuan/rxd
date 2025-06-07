package com.tsubuan.rxd.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tsubuan.rxd.model.Radiko;
import java.time.LocalDateTime;
import java.time.LocalDate;



public interface RadikoRepository extends JpaRepository<Radiko, Long> {
  Optional<Radiko> findByProgId(String progId);

  List<Radiko> findByRadioDate(LocalDate radioDate);
  
  @Query("SELECT r FROM Radiko r LEFT JOIN Program p ON p.radiko=r WHERE r.dateTime > ?1 AND p IS NULL")
  List<Radiko> findByImportable(LocalDateTime localDateTime);
}
