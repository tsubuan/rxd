package com.tsubuan.rxd.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.tsubuan.rxd.model.Program;

public interface ProgramRepository extends JpaRepository<Program, Long>, JpaSpecificationExecutor<Program> {
  @Query("SELECT p FROM Program p LEFT JOIN FETCH p.station s WHERE p.contentLength = :contentLength")
  List<Program> findByContentLength(Long contentLength);

  @Query("SELECT p FROM Program p LEFT JOIN FETCH p.station s WHERE p.radioDate BETWEEN :start AND :end ORDER BY p.dateTime")
  List<Program> findByRadioDateBetweenOrderByDateTime(LocalDate start, LocalDate end);

  List<Program> findByRadioDateGreaterThanAndContentLengthGreaterThanOrderByDateTime(LocalDate radioDate, Long contentLength);

  List<Program> findByCodeAndDateTime(String code, LocalDateTime dateTime);

  @Query("SELECT p FROM Program p INNER JOIN FETCH p.station s WHERE s.code = :stationCode AND p.dateTime = :dateTime ORDER BY p.dateTime")
  List<Program> findByStationCodeAndDateTime(String stationCode, LocalDateTime dateTime);

  List<Program> findByRadioDateGreaterThan(LocalDate radioDate);

  Optional<Program> findByProgId(String progId);

  @Query("SELECT DISTINCT p.radioDate FROM Program p WHERE p.radioDate BETWEEN :startDate AND :endDate ORDER BY p.radioDate")
  List<LocalDate> findFetchedDateBetween(LocalDate startDate, LocalDate endDate);

  Optional<Program> findByStationIdAndDateTime(Long stationId, LocalDateTime dateTime);
}
