package com.tsubuan.rxd.model;

public enum EventColor {
  /** スケジュール済み */
  SCHEDULED("blue"),
  /** 保存済み */
  DOWNLOADED("green"),
  /** スケジュールなし */
  UNSCHEDULED("cyan"),
  /** スケジュール済み、未保存 */
  MISSED("red"),
  /** スケジュールなし、過去 */
  OTHER("gray");

  private String color;

  EventColor(String color) {
    this.color = color;
  }

  public String getColor() {
    return this.color;
  }
}
