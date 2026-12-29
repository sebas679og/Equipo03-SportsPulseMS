package com.sportspulse.fixtures.integration.msteams;

import com.sportspulse.fixtures.integration.msteams.dto.TeamResponse;

/** Interface for Teams Client to fetch team details. */
public interface TeamsClient {

  /**
   * Get team details by team ID.
   *
   * @param teamId the ID of the team
   * @return the team response containing team details
   */
  TeamResponse getTeamById(Long teamId);
}
