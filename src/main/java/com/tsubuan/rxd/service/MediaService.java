package com.tsubuan.rxd.service;

import java.io.File;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import com.tsubuan.rxd.config.AppProperties;
import com.tsubuan.rxd.model.Channel;
import com.tsubuan.rxd.model.Program;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MediaService {
  private final AppProperties appProperties;

  private static final DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmm");

  public File getMediaFile(final Channel channel, final Program program) {
    File mediaDirectory = new File(appProperties.getContentsDir(), channel.getCode());
    String filename = DATETIME_FORMAT.format(program.getDateTime()) + "-" + program.getCode() +".m4a";
    return new File(mediaDirectory, filename);
  }
}
