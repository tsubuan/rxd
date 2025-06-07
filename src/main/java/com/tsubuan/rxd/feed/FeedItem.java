package com.tsubuan.rxd.feed;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FeedItem {
  @JacksonXmlProperty
  private String title;

  @JacksonXmlProperty(localName = "itunes:author")
  private String author;

  @JacksonXmlProperty
  private String guid;

  @JacksonXmlProperty
  private String pubDate;

  @JacksonXmlProperty(localName = "itunes:duration")
  private String duration;

  @JacksonXmlProperty
  private Enclosure enclosure;
}
