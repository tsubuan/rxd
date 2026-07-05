package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import lombok.Data;

@Data
public class ProfileJson implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private String id;
  private String unit;
  private String unitName;
  private String url;
  private String nameJa;
  private String nameEn;
  private String nameReading;
  private String avatarUrl;
  private List<String> profileUrls;
  private List<ProfileDetail> details;
  private String colorCode;
}
