package com.sportspulse.fixtures.exceptions;

/** Exception thrown when a requested resource is not found. */
public class CustomNotFoundException extends RuntimeException {
  public CustomNotFoundException(String message) {
    super(message);
  }
}
