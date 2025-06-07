package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "programs")
public class Program implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String code;

  private String title;

  private String artists;

  @JsonIgnore
  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "stationCode", referencedColumnName = "code")
  private Station station;

  public String getStationCode() {
    return station.getCode();
  }

  public String getStationName() {
    return station.getName();
  }

  private LocalDate radioDate;

  private LocalDateTime dateTime;

  private Integer duration;

  private String artwork;

  private String description;

  private String info;

  @JsonIgnore
  @OneToOne
  @JoinColumn(name = "radiko_id")
  private Radiko radiko;

  @JsonIgnore
  @ManyToOne
  @JoinColumn(name = "template_id")
  private Template template;

  private Long length;
}
