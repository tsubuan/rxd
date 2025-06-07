package com.tsubuan.rxd.converter;

import java.time.DayOfWeek;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class DayOfWeekToIntegerConverter implements AttributeConverter<DayOfWeek, Integer> {

  @Override
  public Integer convertToDatabaseColumn(DayOfWeek attribute) {
    if (attribute != null) {
      return attribute.getValue();
    }
    return null;
  }

  @Override
  public DayOfWeek convertToEntityAttribute(Integer dbData) {
    if (dbData != null) {
      return DayOfWeek.of(dbData);
    }
    return null;
  }
  
}
