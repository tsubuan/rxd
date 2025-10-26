package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tsubuan.rxd.converter.LocalTimeToStringConverter;
import com.tsubuan.rxd.converter.StringListConverter;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "templates")
public class Template implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String code;

  private String title;

  private String titlePattern;

  @Convert(converter = StringListConverter.class)
  private List<String> artists;

  @JsonIgnore
  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "stationCode", referencedColumnName = "code")
  private Station station;

  @JsonProperty
  public String stationCode() {
    return station.getCode();
  }

  @JsonProperty
  public String stationName() {
    return station.getName();
  }

  private String artwork;

  private DayOfWeek dayOfWeek;

  @Convert(converter = LocalTimeToStringConverter.class)
  private LocalTime startTime;

  private boolean autoImport;
}
