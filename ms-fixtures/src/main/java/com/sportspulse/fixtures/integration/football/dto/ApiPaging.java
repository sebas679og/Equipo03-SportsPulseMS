package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Clase que representa la paginación de una respuesta API.
 *
 * @param current Número actual de la página.
 * @param total Número total de elementos.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiPaging(int current, int total) {}
