package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Data Transfer Object for external league data.
 *
 * @param id the unique identifier of the league
 * @param name the name of the league
 * @param country the country where the league is based
 * @param logo the URL of the league's logo
 * @param flag the URL of the country's flag
 * @param season the current season of the league
 * @param round the current round of the league
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiLeague(
    long id, String name, String country, String logo, String flag, int season, String round) {}
