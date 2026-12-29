package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents the data of a fixture in the API, including details about the fixture, league, teams,
 * goals, and score.
 *
 * @param fixture The fixture details.
 * @param league The league information.
 * @param teams The teams participating in the fixture.
 * @param goals The goals scored in the fixture.
 * @param score The score of the fixture.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiFixtureData(
    ApiFixture fixture, ApiLeague league, ApiTeams teams, ApiGoals goals, ApiScore score) {}
