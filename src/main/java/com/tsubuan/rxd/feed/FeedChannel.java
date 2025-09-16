package com.tsubuan.rxd.feed;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FeedChannel {
  @JacksonXmlProperty
  private String title;

  @JacksonXmlProperty
  private String language;

  @JacksonXmlProperty
  private String descrition;

  @JacksonXmlProperty
  private String link;

  @JacksonXmlProperty(localName = "itunes:category")
  private ItunesCategory category;

  @JacksonXmlProperty(localName = "itunes:explicit")
  private String explicit;

  @JacksonXmlProperty(localName = "itunes:type")
  private String type;

  @JacksonXmlProperty(localName = "itunes:image")
  private ItunesImage image;
  
  @JacksonXmlElementWrapper(useWrapping = false)
  private List<FeedItem> item;
}
