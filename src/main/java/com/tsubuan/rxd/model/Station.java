package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "stations")
public class Station implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String code;

  private String name;

  private String asciiName;

  private String logo;

  private String banner;

  private String link;

  @JsonIgnore
  @ManyToOne
  @JoinColumn(name = "area_id")
  private Area area;

  @JsonIgnore
  @ManyToOne
  @JoinColumn(name = "region_id")
  private Region region;

  public String getAreaCode() {
    return area.getCode();
  }
}
