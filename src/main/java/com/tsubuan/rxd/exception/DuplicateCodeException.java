package com.tsubuan.rxd.exception;

public class DuplicateCodeException extends RuntimeException {
  public DuplicateCodeException() {
  }

  public DuplicateCodeException(String message) {
    super(message);
  }

  public DuplicateCodeException(String message, Throwable cause) {
    super(message, cause);
  }
}
