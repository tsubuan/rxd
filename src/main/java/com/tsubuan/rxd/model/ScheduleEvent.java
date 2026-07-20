package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.tsubuan.rxd.converter.LocalDateToStringConverter;

import jakarta.persistence.Convert;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ScheduleEvent implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private Long id;
  
  private String title;

  @Convert(converter = LocalDateToStringConverter.class)
  private LocalDateTime start;

  @Convert(converter = LocalDateToStringConverter.class)
  private LocalDateTime end;

  private String color;

  private EventPayload payload;
}
