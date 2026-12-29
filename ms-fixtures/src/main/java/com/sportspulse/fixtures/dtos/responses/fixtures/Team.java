package com.sportspulse.fixtures.dtos.responses.fixtures;

import lombok.Builder;
import lombok.Value;

/** Data Transfer Object for Team. */
@Value
@Builder
public class Team {
  Long id;
  String name;
  String logo;
  Integer goals;
}
