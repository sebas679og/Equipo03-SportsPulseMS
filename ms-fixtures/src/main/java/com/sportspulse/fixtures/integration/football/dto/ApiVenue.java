package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data Transfer Object for external venue.
 *
 * @param id the unique identifier of the venue
 * @param name the name of the venue
 * @param city the city where the venue is located
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiVenue(long id, String name, String city) {}
