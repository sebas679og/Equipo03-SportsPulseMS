package com.sportspulse.fixtures.dtos.responses;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import lombok.Builder;
import lombok.Getter;
import lombok.Value;

/** DTO for representing an error response. */
@Value
@Builder
@Getter
public class ErrorResponse {
  int code;
  String name;
  String description;

  @Builder.Default Instant timestamp = Instant.now().truncatedTo(ChronoUnit.MILLIS);
}
