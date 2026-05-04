package com.tsubuan.rxd.form;

import java.io.Serial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SearchForm implements java.io.Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @NotBlank
  private String keyword;

  private String start;

  private String end;

  @Pattern(regexp = "^(past|future)?$")
  private String filter;

  private String area;

  private String region;
}
