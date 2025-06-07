package com.tsubuan.rxd.radiko;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Data;

@Data
public class RadikoProgram {
  @JacksonXmlProperty(isAttribute = true)
  private String id;

  @JacksonXmlProperty(isAttribute = true)
  private String ft;

  @JacksonXmlProperty(isAttribute = true)
  private String to;

  @JacksonXmlProperty(isAttribute = true)
  private String ftl;

  @JacksonXmlProperty(isAttribute = true)
  private String tol;

  @JacksonXmlProperty(isAttribute = true)
  private String dur;

  @JacksonXmlProperty(isAttribute = true)
  private String title;

  @JacksonXmlProperty
  private String url;

  @JacksonXmlProperty(localName = "url_link")
  private String urlLink;

  @JacksonXmlProperty
  private String desc;

  @JacksonXmlProperty
  private String info;

  @JacksonXmlProperty
  private String pfm;

  @JacksonXmlProperty
  private String img;

  @JacksonXmlElementWrapper(localName = "tag")
  @JacksonXmlProperty(localName = "item")
  private List<RadikoTag> tags;

  @JacksonXmlProperty(localName = "genre")
  private RadikoGenre genres;

  @JacksonXmlElementWrapper(localName = "metas")
  @JacksonXmlProperty(localName = "meta")
  private List<RadikoMeta> metas;
}
