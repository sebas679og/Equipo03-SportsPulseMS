package com.sportspulse.fixtures.exceptions;

/** Excepción personalizada para solicitudes inválidas. */
public class CustomBadRequestException extends RuntimeException {
  public CustomBadRequestException(String message) {
    super(message);
  }
}
