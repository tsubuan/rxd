package com.tsubuan.rxd.controller;

import java.util.Optional;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.tsubuan.rxd.feed.FeedRss;
import com.tsubuan.rxd.service.FeedService;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
public class FeedController {
  private static final String DEFAULT_FEED_CHANNEL = "radiko";

  private final FeedService feedService;

  @GetMapping(value = {"/feed", "/feed/", "/feed/{code}"}, produces = MediaType.APPLICATION_RSS_XML_VALUE)
  public FeedRss getFeed(@PathVariable(name = "code", required = false) Optional<String> code) {
    return feedService.getFeedRss(code.orElse(DEFAULT_FEED_CHANNEL));
  }
}
