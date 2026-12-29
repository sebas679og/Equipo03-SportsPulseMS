package com.sportspulse.fixtures.dtos.responses.fixtures;

import java.util.List;
import lombok.Builder;
import lombok.Value;

/** Response object for fixtures. */
@Value
@Builder
public class FixturesResponse {
  List<Fixture> data;
}
