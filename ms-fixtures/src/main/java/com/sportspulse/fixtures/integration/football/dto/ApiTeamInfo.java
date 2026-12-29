package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data Transfer Object representing team information from the API-Football.
 *
 * @param id the unique identifier of the team
 * @param name the name of the team
 * @param logo the URL of the team's logo
 * @param winner a boolean indicating if the team is a winner
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiTeamInfo(long id, String name, String logo, Boolean winner) {}
