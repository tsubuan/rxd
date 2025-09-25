package com.tsubuan.rxd.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import com.tsubuan.rxd.model.SearchFilter;

@Component
public class StringToSearchFilterConverter implements Converter<String, SearchFilter> {
  @Override
  public SearchFilter convert(@NonNull String source) {
    if (source.isEmpty()) {
      return null;
    }
    return SearchFilter.valueOf(source.toUpperCase());
  }
}
