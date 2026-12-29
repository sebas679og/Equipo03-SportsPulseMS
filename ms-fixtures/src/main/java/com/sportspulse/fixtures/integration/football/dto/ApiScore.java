package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** External marker class for API Score. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiScore(
    ApiScoreDetail halftime,
    ApiScoreDetail fulltime,
    ApiScoreDetail extratime,
    ApiScoreDetail penalty) {}
