package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.validator.constraints.URL;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProgramForm implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private Long id;

  @NotBlank
  @Size(max = 256)
  private String title;

  private List<String> artists;

  @NotBlank
  @Size(max = 16)
  @Pattern(regexp = "^[-a-zA-Z0-9_]+$")
  private String stationCode;

  @NotNull
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
  private LocalDateTime dateTime;

  @Positive
  private Integer duration;

  @URL
  @Size(max = 256)
  private String url;

  @URL
  @Size(max = 256)
  private String artwork;

  @Size(max = 4096)
  private String description;

  @Size(max = 4096)
  private String info;

  private List<String> tags;

  @Size(max = 32)
  @Pattern(regexp = "^[a-zA-Z0-9_]+$")
  private String code;
}
