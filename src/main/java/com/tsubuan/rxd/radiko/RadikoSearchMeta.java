package com.tsubuan.rxd.radiko;

import java.util.List;

import lombok.Data;

@Data
public class RadikoSearchMeta {
  private List<String> key;
  private List<String> stationId;
  private List<String> areaId;
  private List<String> regionId;
  private List<String> culAreaId;
  private List<String> genreId;
  private String startDay;
  private String endDay;
  private String filter;
  private int resultCount;
  private int rowLimit;
  private int pageIdx;
}
