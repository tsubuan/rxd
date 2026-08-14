package com.tsubuan.rxd.config;

import java.io.File;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Component
@ConfigurationProperties(prefix = "rxd")
public class AppProperties {
  private String apiUrl;

  private File contentsDir;

  private String contentsPrefix;

  private String imageDir;

  private String imagePrefix;

  private Integer feedPeriod;

  private List<String> realtimeOnly;

  private Integer minDuration;
}
