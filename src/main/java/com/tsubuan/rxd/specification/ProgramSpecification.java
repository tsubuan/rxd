package com.tsubuan.rxd.specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.tsubuan.rxd.model.Program;
import com.tsubuan.rxd.model.Station;

import jakarta.persistence.criteria.JoinType;

@Component
public class ProgramSpecification {
  public Specification<Program> buildFindAllSpecification(Optional<String> from, Optional<String> to, Optional<String> station, Optional<String> keyword, Optional<Boolean> scheduledOnly) {
    LocalDate startDate = from.map(f -> LocalDate.parse(f, DateTimeFormatter.ISO_LOCAL_DATE)).orElse(LocalDateTime.now().minusHours(5).toLocalDate());
    LocalDate endDate = to.map(f -> LocalDate.parse(f, DateTimeFormatter.ISO_LOCAL_DATE)).orElse(LocalDate.of(9999, 12, 31));
    return Specification.allOf(join(), radioDateAfter(startDate), radioDateBefore(endDate))
      .and(station.map(this::hasStationCode).orElse(Specification.<Program>unrestricted()))
      .and(keyword.map(this::hasKeyword).orElse(Specification.<Program>unrestricted()))
      .and(scheduledOnly.map(this::isScheduled).orElse(Specification.<Program>unrestricted()));
  }

  private Specification<Program> join() {
    return (root, query, criteriaBuilder) -> {
      root.fetch("station", JoinType.LEFT);
      return criteriaBuilder.conjunction();
    };
  }

  private Specification<Program> radioDateAfter(LocalDate start) {
    return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("radioDate"), start);
  }

  private Specification<Program> radioDateBefore(LocalDate end) {
    return (root, query, criteriaBuilder) -> criteriaBuilder.lessThanOrEqualTo(root.get("radioDate"), end);
  }

  private Specification<Program> hasStationCode(String stationCode) {
    return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.<Station>get("station").get("code"), stationCode);
  }

  private Specification<Program> hasKeyword(String keyword) {
    return (root, query, criteriaBuilder) -> criteriaBuilder.or(
      criteriaBuilder.like(root.get("title"), "%" + keyword + "%"),
      criteriaBuilder.like(root.get("artists").as(String.class), "%" + keyword + "%"),
      criteriaBuilder.like(root.get("description"), "%" + keyword + "%"),
      criteriaBuilder.like(root.get("info"), "%" + keyword + "%")
    );
  }

  private Specification<Program> isScheduled(Boolean scheduledOnly) {
    return (root, query, criteriaBuilder) -> {
      if (scheduledOnly) {
        return criteriaBuilder.isNotNull(root.get("code"));
      } else {
        return criteriaBuilder.conjunction();
      }
    };
  }
}
