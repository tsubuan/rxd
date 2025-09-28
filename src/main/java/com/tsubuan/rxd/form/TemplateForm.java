package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import org.hibernate.validator.constraints.URL;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TemplateForm implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private Long id;

  @NotBlank
  @Size(max = 32)
  @Pattern(regexp = "^[a-zA-Z0-9_]+$")
  private String code;

  @NotBlank
  @Size(max = 256)
  private String title;

  @NotBlank
  @Size(max = 256)
  private String titlePattern;

  private List<@NotBlank @Pattern(regexp = "^[^,]+$") String> artists;

  @NotBlank
  @Size(max = 15)
  @Pattern(regexp = "^[-a-zA-Z0-9_]+$")
  private String stationCode;

  @URL
  @Size(max = 256)
  private String artwork;

  private DayOfWeek dayOfWeek;

  @DateTimeFormat(pattern = "HH:mm")
  private LocalTime startTime;

  private boolean autoImport;
}
