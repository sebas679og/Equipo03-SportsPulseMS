package com.sportspulse.fixtures.integration.msteams;

import com.sportspulse.fixtures.config.constants.ApiPaths;
import com.sportspulse.fixtures.exceptions.CustomBadGatewayException;
import com.sportspulse.fixtures.exceptions.CustomServiceUnavailableException;
import com.sportspulse.fixtures.integration.msteams.dto.TeamResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

/** Implementation of the TeamsClient interface for communicating with the Microsoft Teams API. */
@Slf4j
@Component
public class TeamsClientImpl implements TeamsClient {

  private final WebClient teamsWebClient;

  public TeamsClientImpl(@Qualifier("msTeamsWebClient") WebClient teamsWebClient) {
    this.teamsWebClient = teamsWebClient;
  }

  /** {@inheritDoc} */
  @Override
  public TeamResponse getTeamById(Long teamId) {
    TeamResponse response;
    try {
      response =
          teamsWebClient
              .get()
              .uri(ApiPaths.MsTeams.TEAM_BY_ID, teamId)
              .retrieve()
              .bodyToMono(TeamResponse.class)
              .block();
    } catch (WebClientResponseException exception) {
      if (log.isErrorEnabled()) {
        log.error("Teams service returned HTTP {} for team {}", exception.getStatusCode(), teamId);
      }
      throw new CustomBadGatewayException("Unable to retrieve team information from Teams service");
    } catch (WebClientRequestException exception) {
      if (log.isErrorEnabled()) {
        log.error("Teams service is unreachable for team {}", teamId, exception);
      }
      throw new CustomBadGatewayException("Teams service is unreachable");
    }

    if (response == null) {
      throw new CustomServiceUnavailableException("Teams service returned an empty response");
    }
    return response;
  }
}
