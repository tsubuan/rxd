package com.tsubuan.rxd.radiko;

import java.util.List;

import lombok.Data;

@Data
public class RadikoSearchResponse {
  private RadikoSearchMeta meta;
  private List<RadikoSearchData> data;
}
