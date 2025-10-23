package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChannelForm implements Serializable {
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

  @Size(max = 256)
  private String link;

  @Size(max = 256)
  private String artwork;

  @Size(max = 4096)
  private String description;

  @Min(0)
  private int feedPeriod;
}
