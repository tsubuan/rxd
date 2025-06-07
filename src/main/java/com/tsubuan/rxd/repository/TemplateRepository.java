package com.tsubuan.rxd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tsubuan.rxd.model.Template;

public interface TemplateRepository extends JpaRepository<Template, Long> {
  List<Template> findByAutoImport(boolean autoImport);
}
