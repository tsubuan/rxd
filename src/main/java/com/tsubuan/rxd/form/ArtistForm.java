package com.tsubuan.rxd.form;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

import com.tsubuan.rxd.converter.LocalDateToStringConverter;

import jakarta.persistence.Convert;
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

  @Size(max = 32)
  private String code;

  @NotBlank
  @Size(max = 128)
  private String name;

  @Convert(converter = LocalDateToStringConverter.class)
  private LocalDate birthday;

  @Size(max = 32)
  private String unitCode;

  private boolean needFix;

  private boolean checked;

  @NotNull @Min(1) @Max(9999)
  private Integer sortOrder;
}
