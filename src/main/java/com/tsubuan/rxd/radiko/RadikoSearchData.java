package com.tsubuan.rxd.radiko;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RadikoSearchData {
  @JsonProperty("start_time")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime startTime;

  @JsonProperty("end_time")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime endTime;

  @JsonProperty("program_date")
  @JsonFormat(pattern = "yyyyMMdd")
  private LocalDate programDate;

  @JsonProperty("start_time_s")
  private String startTimeS;

  @JsonProperty("end_time_s")
  private String endTimeS;

  @JsonProperty("program_url")
  private String programUrl;

  @JsonProperty("station_id")
  private String stationId;

  @JsonProperty("performer")
  private String performer;

  @JsonProperty("title")
  private String title;

  @JsonProperty("description")
  private String description;

  @JsonProperty("info")
  private String info;

  @JsonProperty("status")
  private String status;
  
  @JsonProperty("img")
  private String img;

  @JsonProperty("ts_in_ng")
  private int tsInNg;

  @JsonProperty("ts_out_ng")
  private int tsOutNg;

  private int tsplusInNg;

  @JsonProperty("tsplus_out_ng")
  private int tsplusOutNg;
}
