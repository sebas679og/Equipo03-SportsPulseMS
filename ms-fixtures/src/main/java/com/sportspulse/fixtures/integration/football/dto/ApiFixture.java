package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.Instant;

/**
 * Represents a fixture in the football integration API.
 *
 * @param id the unique identifier of the fixture
 * @param referee the referee of the fixture
 * @param timezone the timezone of the fixture
 * @param date the date of the fixture
 * @param timestamp the timestamp of the fixture
 * @param periods the periods of the fixture
 * @param venue the venue of the fixture
 * @param status the status of the fixture
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiFixture(
    long id,
    String referee,
    String timezone,
    Instant date,
    long timestamp,
    ApiPeriods periods,
    ApiVenue venue,
    ApiStatus status) {}
