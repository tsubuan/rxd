package com.tsubuan.rxd.controller;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.http.converter.xml.MappingJackson2XmlHttpMessageConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import com.tsubuan.rxd.feed.FeedRss;
import com.tsubuan.rxd.service.FeedService;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
public class FeedController {
  private static final String DEFAULT_FEED_CHANNEL = "radiko";

  private final FeedService feedService;

  @GetMapping(value = {"/feed", "/feed/{code}"}, produces = MediaType.APPLICATION_RSS_XML_VALUE)
  public FeedRss getFeed(@PathVariable Optional<String> code) {
    return feedService.getFeedRss(code.orElse(DEFAULT_FEED_CHANNEL));
  }

  @Bean 
  MappingJackson2XmlHttpMessageConverter mappingJackson2XmlHttpMessageConverter(
      Jackson2ObjectMapperBuilder builder) {
    XmlMapper xmlMapper = builder.createXmlMapper(true).build();
    xmlMapper.configure(ToXmlGenerator.Feature.WRITE_XML_DECLARATION, true);
    return new MappingJackson2XmlHttpMessageConverter(xmlMapper);
  }
}
