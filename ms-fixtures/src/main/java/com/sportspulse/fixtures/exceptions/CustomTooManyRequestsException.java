package com.sportspulse.fixtures.exceptions;

/** Exception thrown when there are too many requests. */
public class CustomTooManyRequestsException extends RuntimeException {
  public CustomTooManyRequestsException(String message) {
    super(message);
  }
}
