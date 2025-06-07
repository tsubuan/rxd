package com.tsubuan.rxd.radiko;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Data;

@Data
public class RadikoItem {
  @JacksonXmlProperty(isAttribute = true)
  private String id;

  @JacksonXmlProperty
  private String name;
}
