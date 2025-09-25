package com.tsubuan.rxd.radiko;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class RadikoSearchData {
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime startTime;

  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime endTime;

  @JsonFormat(pattern = "yyyyMMdd")
  private LocalDate programDate;

  private String startTimeS;

  private String endTimeS;

  private String programUrl;

  private String stationId;

  private String performer;

  private String title;

  private String description;

  private String info;

  private String status;

  private String img;

  private int tsInNg;

  private int tsOutNg;

  private int tsplusInNg;

  private int tsplusOutNg;
}
