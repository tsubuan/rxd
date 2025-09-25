package com.tsubuan.rxd.model;

public enum SearchFilter {
  ALL(""),
  FUTURE("future"),
  PAST("past");

  private final String value;

  SearchFilter(final String value) {
    this.value = value;
  }

  public String getValue() {
    return this.value;
  }
}
