package com.sportspulse.fixtures.exceptions;

/** Exception thrown when a user is not authorized to access a resource. */
public class CustomUnauthorizedException extends RuntimeException {
  public CustomUnauthorizedException(String message) {
    super(message);
  }
}
