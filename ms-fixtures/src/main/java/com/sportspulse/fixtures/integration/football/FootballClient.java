package com.sportspulse.fixtures.integration.football;

import com.sportspulse.fixtures.integration.football.dto.ApiFixtureResponse;
import com.sportspulse.fixtures.utils.Status;
import java.time.LocalDate;

/** Interfaz para el cliente de fútbol que se encarga de obtener los fixtures desde una API. */
public interface FootballClient {

  /**
   * Obtiene los fixtures de fútbol.
   *
   * @param league El ID de la liga.
   * @param team El ID del equipo.
   * @param date La fecha de los fixtures.
   * @param status El estatus de los fixtures.
   * @param season La temporada de los fixtures.
   * @return Un objeto ApiFixtureResponse con los detalles de los fixtures.
   */
  ApiFixtureResponse getFixtures(
      Integer league, Integer team, LocalDate date, Status status, Integer season);
}
