package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Representa los equipos en un partido de fútbol.
 *
 * @param home Información del equipo local.
 * @param away Información del equipo visitante.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiTeams(ApiTeamInfo home, ApiTeamInfo away) {}
