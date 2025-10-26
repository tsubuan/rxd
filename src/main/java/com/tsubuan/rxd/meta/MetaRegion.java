package com.tsubuan.rxd.meta;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.tsubuan.rxd.model.Region;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@JsonRootName("region")
@RequiredArgsConstructor
public class MetaRegion implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @JsonIgnore
  private final Region region;

  public Long getId() {
    return region.getId();
  }

  public String getCode() {
    return region.getCode();
  }

  public String getName() {
    return region.getName();
  }

  public String getShortName() {
    return region.getShortName();
  }
  
  @Getter
  private final List<MetaArea> areas;
}
