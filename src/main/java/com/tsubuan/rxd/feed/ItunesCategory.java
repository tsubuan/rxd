package com.tsubuan.rxd.feed;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ItunesCategory {
  @JacksonXmlProperty(isAttribute = true)
  private String text;
}
