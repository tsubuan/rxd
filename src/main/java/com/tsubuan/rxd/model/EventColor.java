package com.tsubuan.rxd.model;

public enum EventColor {
  /** スケジュール済み */
  BLUE,
  /** 保存済み */
  GREEN,
  /** スケジュールなし */
  YELLOW,
  /** スケジュール済み、未保存 */
  RED,
  /** スケジュールなし、過去 */
  GRAY;

  @Override
  public String toString() {
    return name().toLowerCase();
  }
}
