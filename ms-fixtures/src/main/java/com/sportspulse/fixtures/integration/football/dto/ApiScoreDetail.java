package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Detalle del marcador de un partido de fútbol.
 *
 * @param home Puntos del equipo local.
 * @param away Puntos del equipo visitante.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiScoreDetail(Integer home, Integer away) {}
