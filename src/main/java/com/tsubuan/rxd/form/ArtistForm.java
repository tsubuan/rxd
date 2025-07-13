package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ArtistForm implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  private Long id;

  @NotBlank
  @Size(max = 128)
  private String name;

  @Size(max = 32)
  private String unitCode;

  private boolean needFix;

  private boolean checked;

  @NotNull @Min(1) @Max(9999)
  private Integer sortOrder;
}
