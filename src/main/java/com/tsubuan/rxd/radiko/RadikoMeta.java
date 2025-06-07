package com.tsubuan.rxd.radiko;


import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Data;

@Data
public class RadikoMeta {
  @JacksonXmlProperty
  private String name;

  @JacksonXmlProperty
  private String value;
}
