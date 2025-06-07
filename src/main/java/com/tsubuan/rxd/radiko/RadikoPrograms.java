package com.tsubuan.rxd.radiko;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Data;

@Data
public class RadikoPrograms {
  @JacksonXmlProperty
  private String date;

  @JacksonXmlElementWrapper(useWrapping = false)
  @JacksonXmlProperty(localName = "prog")
  private List<RadikoProgram> programs;
}
