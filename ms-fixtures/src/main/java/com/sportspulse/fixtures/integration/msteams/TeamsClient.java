package com.sportspulse.fixtures.integration.msteams;

import com.sportspulse.fixtures.integration.msteams.dto.TeamResponse;

public interface TeamsClient {
    TeamResponse getTeamById(Long teamId);
}

