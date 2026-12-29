package com.sportspulse.fixtures.stubs;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

/** Stub class for API-Football fixtures. */
public class ApiFootballFixtures {

  private final WireMockExtension wireMock;

  public ApiFootballFixtures(WireMockExtension wireMock) {
    this.wireMock = wireMock;
  }

  /**
   * Stub for getting fixtures by date.
   *
   * @param date the date to filter fixtures
   */
  public void stubByDate(String date) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("date", equalTo(date))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.OK.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-by-date.json")));
  }

  /**
   * Stub para el plan de error.
   *
   * @param date la fecha para filtrar los fixtures
   */
  public void stubByErrorPlan(String date) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("date", equalTo(date))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.OK.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-by-error-plan-date.json")));
  }

  /**
   * Stub para obtener fixtures por liga y temporada.
   *
   * @param league la liga para filtrar los fixtures
   * @param season la temporada para filtrar los fixtures
   */
  public void stubByLeagueAndSeason(String league, String season) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("league", equalTo(league))
            .withQueryParam("season", equalTo(season))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.OK.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-by-league-and-season.json")));
  }

  /**
   * Stub para obtener fixtures por estado, temporada y liga.
   *
   * @param status el estado para filtrar los fixtures
   * @param season la temporada para filtrar los fixtures
   * @param league la liga para filtrar los fixtures
   */
  public void stubByStatusSeasonAndLeague(String status, String season, String league) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("status", equalTo(status))
            .withQueryParam("league", equalTo(league))
            .withQueryParam("season", equalTo(season))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.OK.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile(
                        "api-football/fixtures/fixtures-by-status-season-and-league.json")));
  }

  /**
   * Stub para obtener fixtures por estado, temporada y equipo.
   *
   * @param status el estado para filtrar los fixtures
   * @param season la temporada para filtrar los fixtures
   * @param team el equipo para filtrar los fixtures
   */
  public void stubByStatusSeasonAndTeam(String status, String season, String team) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("status", equalTo(status))
            .withQueryParam("team", equalTo(team))
            .withQueryParam("season", equalTo(season))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.OK.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile(
                        "api-football/fixtures/fixtures-by-status-season-and-team.json")));
  }

  /**
   * Stub para obtener fixtures por equipo y temporada.
   *
   * @param team el equipo para filtrar los fixtures
   * @param season la temporada para filtrar los fixtures
   */
  public void stubByTeamAndSeason(String team, String season) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("team", equalTo(team))
            .withQueryParam("season", equalTo(season))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.OK.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-by-team-and-season.json")));
  }

  /**
   * Stub para la respuesta 204 No Content.
   *
   * @param date la fecha para filtrar los fixtures
   */
  public void stubByDate_Return204(String date) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("date", equalTo(date))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.NO_CONTENT.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-response-204.json")));
  }

  /**
   * Stub para la respuesta 499.
   *
   * @param date la fecha para filtrar los fixtures
   */
  public void stubByDate_Return499(String date) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("date", equalTo(date))
            .willReturn(
                aResponse()
                    .withStatus(499)
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-response-error.json")));
  }

  /**
   * Stub para la respuesta 500.
   *
   * @param date la fecha para filtrar los fixtures
   */
  public void stubByDate_Return500(String date) {
    wireMock.stubFor(
        get(urlPathEqualTo("/fixtures"))
            .withQueryParam("date", equalTo(date))
            .willReturn(
                aResponse()
                    .withStatus(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .withHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .withBodyFile("api-football/fixtures/fixtures-response-error.json")));
  }

  public void reset() {
    wireMock.resetAll();
  }
}
