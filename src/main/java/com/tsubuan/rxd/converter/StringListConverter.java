package com.tsubuan.rxd.converter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.AttributeConverter;

public class StringListConverter implements AttributeConverter<List<String>, String> {
  private static final String SPLIT_CHAR = ",";

  @Override
  public String convertToDatabaseColumn(List<String> attribute) {
    return attribute != null ? String.join(SPLIT_CHAR, attribute) : null;
  }

  @Override
  public List<String> convertToEntityAttribute(String dbData) {
    return dbData != null && !dbData.isEmpty() ? Arrays.asList(dbData.split(SPLIT_CHAR)) : Collections.emptyList();
  }
}
