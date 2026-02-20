package com.tsubuan.rxd.service;

import java.io.File;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tsubuan.rxd.config.AppProperties;
import com.tsubuan.rxd.exception.NotFoundException;
import com.tsubuan.rxd.feed.Enclosure;
import com.tsubuan.rxd.feed.FeedChannel;
import com.tsubuan.rxd.feed.FeedItem;
import com.tsubuan.rxd.feed.FeedRss;
import com.tsubuan.rxd.feed.ItunesCategory;
import com.tsubuan.rxd.feed.ItunesImage;
import com.tsubuan.rxd.model.Channel;
import com.tsubuan.rxd.repository.ChannelRepository;
import com.tsubuan.rxd.repository.ProgramRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeedService {
  private final AppProperties appProperties;
  private final ChannelRepository channelRepository;
  private final ProgramRepository programRepository;
  private final MediaService mediaService;

  public FeedRss getFeedRss(String channelCode) {
    return FeedRss.builder()
      .version("2.0")
      .itunes("http://www.itunes.com/dtds/podcast-1.0.dtd")
      .content("http://purl.org/rss/1.0/modules/content/")
      .channel(createChannel(channelCode))
      .build();
  }

  private FeedChannel createChannel(final String channelCode) {
    Channel channel = channelRepository.findByCode(channelCode).orElseThrow(() -> new NotFoundException("Channel not found: " + channelCode));
    return FeedChannel.builder()
      .title(channel.getTitle())
      .language("ja")
      .descrition(channel.getDescription())
      .category(new ItunesCategory("Talk"))
      .explicit("false")
      .type("serial")
      .image(new ItunesImage(channel.getArtwork()))
      .item(createItems(channel))
      .build();
  }

  private List<FeedItem> createItems(final Channel channel) {
    LocalDate feedFrom = LocalDate.MIN;
    if (channel.getFeedPeriod() > 0) {
      feedFrom = LocalDate.now().minusDays(channel.getFeedPeriod());
    } 
    return programRepository.findByRadioDateGreaterThanAndContentLengthGreaterThanOrderByDateTime(feedFrom, 0L).stream()
      .map(program -> {
        File mediaFile = mediaService.getMediaFile(channel, program);
        if (mediaFile.canRead()) {
          ZonedDateTime zonedDateTime = ZonedDateTime.ofLocal(program.getDateTime(), ZoneId.systemDefault(), ZoneOffset.UTC);
          String pubDate = zonedDateTime.format(DateTimeFormatter.RFC_1123_DATE_TIME.withZone(ZoneId.of("Asia/Tokyo")));
          String url = appProperties.getContentsPrefix() + channel.getCode() + "/" + mediaFile.getName();
          Enclosure enclosure = new Enclosure(url, mediaFile.length(), "audio/x-m4a");
          return FeedItem.builder()
            .title(DateTimeFormatter.ISO_DATE.format(program.getRadioDate()) + " " + program.getTitle())
            .author(program.getArtists().stream().collect(Collectors.joining(" ")))
            .pubDate(pubDate)
            .guid(url)
            .duration(duration(program.getDuration()))
            .enclosure(enclosure)
            .build();
        } else {
          return null;
        }
      })
      .filter(Objects::nonNull)
      .toList();
  }

  private String duration(int duration) {
    return String.format("%02d:%02d:00", duration / 60, duration % 60);
  }
}
