package com.sportspulse.fixtures.utils.mappers;

import com.sportspulse.fixtures.dtos.responses.fixtures.Fixture;
import com.sportspulse.fixtures.dtos.responses.fixtures.Team;
import com.sportspulse.fixtures.integration.football.dto.ApiTeamInfo;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.assertj.core.api.Assertions.assertThat;

class FixtureMapperTest {

    private final FixtureMapper fixtureMapper = Mappers.getMapper(FixtureMapper.class);

    @Test
    void mapsFootballTeamDetailsBeforeEnrichment() {
        Team team = fixtureMapper.toTeam(new ApiTeamInfo(42, "Example", "football-logo", true), 2);

        assertThat(team.getId()).isEqualTo(42L);
        assertThat(team.getName()).isEqualTo("Example");
        assertThat(team.getLogo()).isEqualTo("football-logo");
        assertThat(team.getGoals()).isEqualTo(2);
    }

    @Test
    void replacesBothTeamLogosAndPreservesOtherFixtureData() {
        Team home = Team.builder().id(10L).name("Home").logo("old-home").goals(1).build();
        Team away = Team.builder().id(20L).name("Away").logo("old-away").goals(0).build();
        Fixture fixture = Fixture.builder().id(7L).homeTeam(home).awayTeam(away).build();

        Fixture enriched = fixtureMapper.withTeamLogos(fixture, "teams-home", "teams-away");

        assertThat(enriched.getId()).isEqualTo(7L);
        assertThat(enriched.getHomeTeam().getLogo()).isEqualTo("teams-home");
        assertThat(enriched.getHomeTeam().getGoals()).isEqualTo(1);
        assertThat(enriched.getAwayTeam().getLogo()).isEqualTo("teams-away");
        assertThat(enriched.getAwayTeam().getGoals()).isZero();
    }
}

