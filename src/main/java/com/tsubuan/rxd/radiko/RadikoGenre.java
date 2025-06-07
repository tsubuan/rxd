package com.tsubuan.rxd.radiko;

import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;

import lombok.Data;

@Data
public class RadikoGenre {
  @JacksonXmlElementWrapper(useWrapping = false)
  private List<RadikoItem> personality = Collections.emptyList();

  @JacksonXmlElementWrapper(useWrapping = false)
  private List<RadikoItem> program = Collections.emptyList();
}
