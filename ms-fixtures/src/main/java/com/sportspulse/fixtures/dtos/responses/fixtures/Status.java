package com.sportspulse.fixtures.dtos.responses.fixtures;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

/** DTO for representing the status of a fixture. */
@Value
@Builder
public class Status {

  @JsonProperty("short")
  String shortName;

  @JsonProperty("long")
  String longName;
}
