package com.troyandev.retail.test.api.exception;

public class DeserializeResponseException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  DeserializeResponseException() {
    super();
  }

  DeserializeResponseException(String message, Throwable cause, boolean enableSuppression,
      boolean writableStackTrace) {
    super(message, cause, enableSuppression, writableStackTrace);
  }

  DeserializeResponseException(String message, Throwable cause) {
    super(message, cause);
  }

  DeserializeResponseException(String message) {
    super(message);
  }

  DeserializeResponseException(Throwable cause) {
    super(cause);
  }
  
}
