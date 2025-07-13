package com.tsubuan.rxd.meta;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.tsubuan.rxd.model.Area;
import com.tsubuan.rxd.model.Station;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@JsonRootName("area")
@RequiredArgsConstructor
public class MetaArea implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @JsonIgnore
  private final Area area;

  public Long getId() {
    return area.getId();
  }

  public String getCode() {
    return area.getCode();
  }

  public String getName() {
    return area.getName();
  }

  public boolean isChecked() {
    return area.isChecked();
  }

  public Long getRegionId() {
    return area.getRegionId();
  }
  
  @Getter
  private final List<Station> stations;
}
