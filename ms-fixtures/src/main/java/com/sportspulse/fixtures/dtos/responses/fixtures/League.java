package com.sportspulse.fixtures.dtos.responses.fixtures;

import lombok.Builder;
import lombok.Value;

/** Data Transfer Object representing a League. */
@Value
@Builder
public class League {
  Long id;
  String name;
  String round;
}
