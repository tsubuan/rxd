package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tsubuan.rxd.converter.LocalDateTimeToStringConverter;
import com.tsubuan.rxd.converter.LocalDateToStringConverter;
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
@Table(name = "programs")
public class Program implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String progId;

  private String title;

  @Convert(converter = StringListConverter.class)
  private List<String> artists;

  private String performers;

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

  @Convert(converter = LocalDateToStringConverter.class)
  private LocalDate radioDate;

  @Convert(converter = LocalDateTimeToStringConverter.class)
  private LocalDateTime dateTime;

  private Integer duration;

  private String url;

  private String artwork;

  private String description;

  private String info;

  @Convert(converter = StringListConverter.class)
  private List<String> tags;

  private String code;

  private String templateCode;

  private long contentLength;

  public boolean isDownloaded() {
    return  contentLength > 0;
  }
}
