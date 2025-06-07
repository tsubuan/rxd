package com.tsubuan.rxd.feed;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Enclosure {
  @JacksonXmlProperty(isAttribute = true)
  private final String url;

  @JacksonXmlProperty(isAttribute = true)
  private final long length;
  
  @JacksonXmlProperty(isAttribute = true)
  private final String type;
}
