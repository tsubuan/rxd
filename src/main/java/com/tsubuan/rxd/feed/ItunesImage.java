package com.tsubuan.rxd.feed;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ItunesImage {
  @JacksonXmlProperty(isAttribute = true)
  private String href;
}
