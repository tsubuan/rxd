package com.tsubuan.rxd.radiko;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Data;

@Data
public class RadikoTag {
  @JacksonXmlProperty
  private String name;
}
