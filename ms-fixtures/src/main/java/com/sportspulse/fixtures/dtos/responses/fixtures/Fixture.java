package com.sportspulse.fixtures.dtos.responses.fixtures;

import java.time.Instant;
import lombok.Builder;
import lombok.Value;

/** Data Transfer Object representing a Fixture (a match) in the system. */
@Value
@Builder
public class Fixture {
  Long id;
  Instant date;
  Status status;
  League league;
  Team homeTeam;
  Team awayTeam;
  Venue venue;
}
