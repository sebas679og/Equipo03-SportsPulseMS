package com.sportspulse.fixtures.exceptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.sportspulse.fixtures.dtos.responses.ErrorResponse;
import com.sportspulse.fixtures.utils.Status;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

class GlobalExceptionHandlerTest {

  private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

  @Test
  void handlesBindingValidationErrors() {
    BindException exception = new BindException(new Object(), "fixtureRequest");
    exception.addError(new FieldError("fixtureRequest", "league", "must be positive"));
    exception.addError(new ObjectError("fixtureRequest", "invalid request"));

    ResponseEntity<ErrorResponse> response = handler.handleBindException(exception);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody().getDescription()).contains("league", "invalid request");
  }

  @Test
  void handlesMethodArgumentNotValid() {
    BindException bindException = new BindException(new Object(), "fixtureRequest");
    bindException.addError(
        new FieldError("fixtureRequest", "team", null, false, null, null, "must be positive"));
    MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
    when(exception.getBindingResult()).thenReturn(bindException);

    ResponseEntity<ErrorResponse> response = handler.handleMethodArgumentNotValid(exception);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody().getDescription()).contains("team");
  }

  @Test
  void handlesEnumDateAndOtherInvalidFormats() {
    ResponseEntity<ErrorResponse> enumResponse =
        handler.customHttpMessageNotReadableException(
            new HttpMessageNotReadableException("invalid", invalidFormat(Status.class, "BAD")));
    assertThat(enumResponse.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(enumResponse.getBody().getDescription()).contains("Allowed values");

    ResponseEntity<ErrorResponse> dateResponse =
        handler.customHttpMessageNotReadableException(
            new HttpMessageNotReadableException(
                "invalid", invalidFormat(LocalDate.class, "2026-99-99")));
    assertThat(dateResponse.getBody().getDescription()).contains("yyyy-MM-dd");

    ResponseEntity<ErrorResponse> otherResponse =
        handler.customHttpMessageNotReadableException(
            new HttpMessageNotReadableException("invalid", invalidFormat(Integer.class, "abc")));
    assertThat(otherResponse.getBody().getDescription()).contains("Invalid value");

    ResponseEntity<ErrorResponse> genericResponse =
        handler.customHttpMessageNotReadableException(
            new HttpMessageNotReadableException("invalid"));
    assertThat(genericResponse.getBody().getDescription()).isEqualTo("Invalid request payload");
  }

  @Test
  void handlesTypeMismatchAndCustomExceptions() {
    MethodArgumentTypeMismatchException mismatch = mock(MethodArgumentTypeMismatchException.class);
    when(mismatch.getName()).thenReturn("league");

    assertThat(handler.handleTypeMismatch(mismatch).getStatusCode())
        .isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(
            handler
                .handleCustomBadRequestException(new CustomBadRequestException("bad"))
                .getStatusCode())
        .isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(
            handler
                .handleCustomUnauthorizedException(new CustomUnauthorizedException("unauth"))
                .getStatusCode())
        .isEqualTo(HttpStatus.UNAUTHORIZED);
    assertThat(
            handler
                .handleCustomNotFoundException(new CustomNotFoundException("missing"))
                .getStatusCode())
        .isEqualTo(HttpStatus.NOT_FOUND);
    assertThat(
            handler
                .handleCustomTooManyRequestsException(new CustomTooManyRequestsException("limit"))
                .getStatusCode())
        .isEqualTo(HttpStatus.TOO_MANY_REQUESTS);
    assertThat(
            handler
                .handleCustomBadGatewayException(new CustomBadGatewayException("gateway"))
                .getStatusCode())
        .isEqualTo(HttpStatus.BAD_GATEWAY);
    assertThat(
            handler
                .handleCustomServiceUnavailableException(
                    new CustomServiceUnavailableException("down"))
                .getStatusCode())
        .isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
  }

  @Test
  void handlesUnexpectedException() {
    ResponseEntity<ErrorResponse> response = handler.handleException(new RuntimeException("boom"));

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    assertThat(response.getBody().getDescription()).isEqualTo("An unexpected error occurred");
  }

  private InvalidFormatException invalidFormat(Class<?> targetType, Object invalidValue) {
    InvalidFormatException exception =
        new InvalidFormatException((JsonParser) null, "invalid format", invalidValue, targetType);
    return (InvalidFormatException)
        JsonMappingException.wrapWithPath(exception, new Object(), "status");
  }
}
