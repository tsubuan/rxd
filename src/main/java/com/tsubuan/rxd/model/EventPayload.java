package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EventPayload implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private String code;
  private List<String> artists;
  private String description;
}
