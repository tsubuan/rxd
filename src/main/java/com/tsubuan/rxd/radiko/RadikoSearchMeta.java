package com.tsubuan.rxd.radiko;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RadikoSearchMeta {
  @JsonProperty("key")
  private List<String> key;

  @JsonProperty("station_id")
  private List<String> stationId;

  @JsonProperty("area_id")
  private List<String> areaId;

  @JsonProperty("region_id")
  private String regionId;

  @JsonProperty("cur_area_id")
  private String curAreaId;

  @JsonProperty("genre_id")
  private List<String> genreId;

  @JsonProperty("start_day")
  private String startDay;

  @JsonProperty("end_day")
  private String endDay;

  @JsonProperty("filter")
  private String filter;

  @JsonProperty("result_count")
  private int resultCount;

  @JsonProperty("row_limit")
  private int rowLimit;
  
  @JsonProperty("page_idx")
  private int pageIdx;
}
