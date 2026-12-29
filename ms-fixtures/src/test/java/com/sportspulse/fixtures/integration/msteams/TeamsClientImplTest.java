package com.sportspulse.fixtures.integration.msteams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sportspulse.fixtures.config.WebClientConfig;
import com.sportspulse.fixtures.config.properties.TeamsProperties;
import com.sportspulse.fixtures.exceptions.CustomBadGatewayException;
import com.sportspulse.fixtures.exceptions.CustomServiceUnavailableException;
import com.sportspulse.fixtures.integration.msteams.dto.TeamResponse;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

class TeamsClientImplTest {

  private MockWebServer mockWebServer;
  private TeamsClientImpl teamsClient;

  @BeforeEach
  void setUp() throws Exception {
    mockWebServer = new MockWebServer();
    mockWebServer.start();

    TeamsProperties properties = new TeamsProperties();
    properties.setBaseUrl(mockWebServer.url("/").toString());
    properties.setApiKey("internal-test-key");
    properties.setConnectTimeoutMs(3000);
    properties.setReadTimeoutMs(3000);
    properties.setWriteTimeoutMs(3000);
    properties.setMemorySize(1);
    WebClient webClient = new WebClientConfig().msTeamsWebClient(properties);
    teamsClient = new TeamsClientImpl(webClient);
  }

  @AfterEach
  void tearDown() throws Exception {
    mockWebServer.shutdown();
  }

  @Test
  void retrievesTeamAndSendsInternalApiKey() throws Exception {
    mockWebServer.enqueue(
        new MockResponse()
            .setResponseCode(200)
            .addHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .setBody("{\"id\":33,\"name\":\"Team\",\"logo\":\"team-logo\"}"));

    TeamResponse team = teamsClient.getTeamById(33L);
    RecordedRequest request = mockWebServer.takeRequest();

    assertThat(team).isEqualTo(new TeamResponse(33, "Team", "team-logo"));
    assertThat(request.getPath()).isEqualTo("/api/teams/33");
    assertThat(request.getHeader("X-Internal-API-Key")).isEqualTo("internal-test-key");
  }

  @Test
  void mapsHttpErrorsToBadGateway() {
    mockWebServer.enqueue(new MockResponse().setResponseCode(404));

    assertThatThrownBy(() -> teamsClient.getTeamById(33L))
        .isInstanceOf(CustomBadGatewayException.class)
        .hasMessage("Unable to retrieve team information from Teams service");
  }

  @Test
  void mapsEmptyResponseToServiceUnavailable() {
    mockWebServer.enqueue(
        new MockResponse()
            .setResponseCode(200)
            .addHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .setBody("null"));

    assertThatThrownBy(() -> teamsClient.getTeamById(33L))
        .isInstanceOf(CustomServiceUnavailableException.class)
        .hasMessage("Teams service returned an empty response");
  }

  @Test
  void mapsConnectionFailureToBadGateway() throws Exception {
    mockWebServer.shutdown();

    assertThatThrownBy(() -> teamsClient.getTeamById(33L))
        .isInstanceOf(CustomBadGatewayException.class)
        .hasMessage("Teams service is unreachable");
  }
}
