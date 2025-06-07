package com.tsubuan.rxd.radiko;

import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import lombok.Data;

@Data
@JacksonXmlRootElement(localName = "radiko")
public class RadikoResponse {
  @JacksonXmlProperty
  private String ttl;

  @JacksonXmlProperty
  private String srvtime;

  @JacksonXmlElementWrapper(localName = "stations")
  @JacksonXmlProperty(localName = "station")
  private List<RadikoStation> stations = Collections.emptyList();
}
