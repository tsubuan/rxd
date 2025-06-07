package com.tsubuan.rxd.feed;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JacksonXmlRootElement(localName = "rss")
public class FeedRss {
  @JacksonXmlProperty(isAttribute = true)
  private String version;

  @JacksonXmlProperty(isAttribute = true, localName = "xmlns:itunes")
  private String itunes;

  @JacksonXmlProperty(isAttribute = true, localName = "xmlns:content")
  private String content;

  @JacksonXmlProperty(localName = "channel")
  private FeedChannel channel;
}
