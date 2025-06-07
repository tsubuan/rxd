package com.tsubuan.rxd.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Program;

public interface ProgramRepository extends JpaRepository<Program, Long> {
  List<Program> findByLength(Long length);

  List<Program> findByRadioDate(LocalDate radioDate);

  List<Program> findByRadioDateGreaterThanAndLengthGreaterThanOrderByDateTime(LocalDate radioDate, Long length);

  List<Program> findByCodeAndDateTime(String code, LocalDateTime dateTime);
}
