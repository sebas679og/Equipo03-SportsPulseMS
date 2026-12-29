package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data Transfer Object for Goals in a football match.
 *
 * @param home the number of goals scored by the home team
 * @param away the number of goals scored by the away team
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiGoals(Integer home, Integer away) {}
