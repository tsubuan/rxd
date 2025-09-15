package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StationForm implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;
  
  private Long id;

  @NotBlank
  @Size(max = 16)
  @Pattern(regexp = "^[-a-zA-Z0-9_]+$")
  private String code;

  @NotBlank
  @Size(max = 32)
  private String stationName;

  private Long areaId;

  @NotBlank @Min(0) @Max(5)
  private Integer rating;
}