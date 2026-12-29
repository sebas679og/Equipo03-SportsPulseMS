package com.sportspulse.fixtures.services;

import com.sportspulse.fixtures.dtos.requests.FixturesQueryParamsRequest;
import com.sportspulse.fixtures.dtos.responses.fixtures.FixturesResponse;

/** Interfaz para el servicio de gestión de fixtures. */
public interface FixtureService {

  /**
   * Obtiene los fixtures según los parámetros de consulta proporcionados.
   *
   * @param queryParams los parámetros de consulta para filtrar los fixtures
   * @return una respuesta que contiene los fixtures solicitados
   */
  FixturesResponse getFixtures(FixturesQueryParamsRequest queryParams);
}
