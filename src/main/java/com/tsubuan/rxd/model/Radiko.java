package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tsubuan.rxd.converter.StringListConverter;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "radikos")
public class Radiko implements Serializable {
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

  private LocalDate radioDate;

  private LocalDateTime dateTime;

  private Integer duration;

  private String url;

  private String artwork;

  private String description;

  private String info;

  @Convert(converter = StringListConverter.class)
  private List<String> tags;

  @JsonIgnore
  @OneToOne(mappedBy = "radiko", fetch = FetchType.EAGER)
  private Program program;

  @Transient
  private String templateCode;

  public String getProgramCode() {
    return program != null ? program.getCode() : null;
  }

  public boolean isDownloaded() {
    return program != null && program.getLength() > 0;
  }
}
