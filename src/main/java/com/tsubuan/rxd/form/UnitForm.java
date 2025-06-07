package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UnitForm implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private Long id;

  @NotBlank
  @Size(max = 32)
  private String code;

  @NotBlank
  @Size(max = 128)
  private String name;

  private boolean checked;
}
