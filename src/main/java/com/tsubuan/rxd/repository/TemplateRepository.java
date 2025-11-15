package com.tsubuan.rxd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tsubuan.rxd.model.Template;

public interface TemplateRepository extends JpaRepository<Template, Long> {
  @Query("SELECT t FROM Template t LEFT JOIN FETCH t.station s WHERE t.autoImport = :autoImport")
  List<Template> findByAutoImport(boolean autoImport);

  List<Template> findByCode(String code);
}
