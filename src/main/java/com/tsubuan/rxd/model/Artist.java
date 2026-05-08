package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tsubuan.rxd.converter.LocalDateToStringConverter;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
@Entity
@Table(name = "artists")
public class Artist implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String code;

  private String name;

  @Convert(converter = LocalDateToStringConverter.class)
  private LocalDate birthday;

  @Transient
  private String avatarUrl;

  @Transient
  private String profileUrl;

  @JsonIgnore
  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "unit_id")
  private Unit unit;

  private boolean needFix;

  private boolean checked;

  private Integer sortOrder;

  public String getUnitCode() {
    return unit != null ? unit.getCode() : "";
  }

  public String getUnitName() {
    return unit != null ? unit.getName() : "";
  }
}
