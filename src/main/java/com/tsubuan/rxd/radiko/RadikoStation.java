package com.tsubuan.rxd.radiko;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Data;

@Data
public class RadikoStation {
  @JacksonXmlProperty(isAttribute = true)
  private String id;

  @JacksonXmlProperty(localName = "progs")
  private RadikoPrograms radikoPrograms;
}
