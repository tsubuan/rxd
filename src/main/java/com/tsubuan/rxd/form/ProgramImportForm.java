package com.tsubuan.rxd.form;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ProgramImportForm {
  private String stationCode;

  private LocalDateTime dateTime;
}

