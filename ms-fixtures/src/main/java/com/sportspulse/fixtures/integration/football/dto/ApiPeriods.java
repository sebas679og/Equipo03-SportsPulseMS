package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data Transfer Object for representing periods in a football match.
 *
 * @param first the first period
 * @param second the second period
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiPeriods(Long first, Long second) {}
