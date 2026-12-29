package com.sportspulse.fixtures.exceptions;

/** Custom exception class to handle bad gateway scenarios. */
public class CustomBadGatewayException extends RuntimeException {
  public CustomBadGatewayException(String message) {
    super(message);
  }
}
