package com.sportspulse.fixtures.dtos.responses.fixtures;

import lombok.Builder;
import lombok.Value;

/** Data Transfer Object for Venue information. */
@Value
@Builder
public class Venue {
  String name;
  String city;
}
