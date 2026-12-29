package com.sportspulse.fixtures.exceptions;

/** Exception thrown when a service is unavailable. */
public class CustomServiceUnavailableException extends RuntimeException {
  public CustomServiceUnavailableException(String message) {
    super(message);
  }
}
