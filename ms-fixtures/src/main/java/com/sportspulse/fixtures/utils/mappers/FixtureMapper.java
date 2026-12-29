package com.sportspulse.fixtures.utils.mappers;

import com.sportspulse.fixtures.dtos.responses.fixtures.Fixture;
import com.sportspulse.fixtures.dtos.responses.fixtures.League;
import com.sportspulse.fixtures.dtos.responses.fixtures.Status;
import com.sportspulse.fixtures.dtos.responses.fixtures.Team;
import com.sportspulse.fixtures.dtos.responses.fixtures.Venue;
import com.sportspulse.fixtures.integration.football.dto.ApiFixtureData;
import com.sportspulse.fixtures.integration.football.dto.ApiLeague;
import com.sportspulse.fixtures.integration.football.dto.ApiStatus;
import com.sportspulse.fixtures.integration.football.dto.ApiTeamInfo;
import com.sportspulse.fixtures.integration.football.dto.ApiVenue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/** Mapper interface for converting between {@link ApiFixtureData} and {@link Fixture} objects. */
@Mapper(componentModel = "spring")
public interface FixtureMapper {

  /**
   * Converts the given {@link ApiFixtureData} to a {@link Fixture}.
   *
   * @param api the {@link ApiFixtureData} to convert
   * @return the converted {@link Fixture}
   */
  @Mapping(target = "id", source = "fixture.id")
  @Mapping(target = "date", source = "fixture.date")
  @Mapping(target = "status", source = "fixture.status")
  @Mapping(target = "league", source = "league")
  @Mapping(target = "venue", source = "fixture.venue")
  @Mapping(target = "homeTeam", expression = "java(toTeam(api.teams().home(), api.goals().home()))")
  @Mapping(target = "awayTeam", expression = "java(toTeam(api.teams().away(), api.goals().away()))")
  Fixture toFixture(ApiFixtureData api);

  /**
   * Converts the given {@link ApiTeamInfo} and goals to a {@link Team}.
   *
   * @param teamInfo the {@link ApiTeamInfo} to convert
   * @param goals the number of goals scored by the team
   * @return the converted {@link Team}
   */
  default Team toTeam(ApiTeamInfo teamInfo, Integer goals) {
    if (teamInfo == null) {
      return null;
    }
    return Team.builder()
        .id(teamInfo.id())
        .name(teamInfo.name())
        .logo(teamInfo.logo())
        .goals(goals)
        .build();
  }

  /**
   * Creates a new {@link Fixture} instance with the team logos set.
   *
   * @param fixture the {@link Fixture} to copy data from
   * @param homeLogo the logo URL for the home team
   * @param awayLogo the logo URL for the away team
   * @return a new {@link Fixture} instance with the team logos set
   */
  default Fixture withTeamLogos(Fixture fixture, String homeLogo, String awayLogo) {
    if (fixture == null) {
      return null;
    }
    return Fixture.builder()
        .id(fixture.getId())
        .date(fixture.getDate())
        .status(fixture.getStatus())
        .league(fixture.getLeague())
        .venue(fixture.getVenue())
        .homeTeam(withLogo(fixture.getHomeTeam(), homeLogo))
        .awayTeam(withLogo(fixture.getAwayTeam(), awayLogo))
        .build();
  }

  private Team withLogo(Team team, String logo) {
    if (team == null) {
      return null;
    }
    return Team.builder()
        .id(team.getId())
        .name(team.getName())
        .logo(logo)
        .goals(team.getGoals())
        .build();
  }

  /**
   * Converts the given {@link ApiStatus} to a {@link Status}.
   *
   * @param status the {@link ApiStatus} to convert
   * @return the converted {@link Status}
   */
  @Mapping(target = "shortName", source = "shortName")
  @Mapping(target = "longName", source = "longName")
  Status toStatus(ApiStatus status);

  /**
   * Converts the given {@link ApiLeague} to a {@link League}.
   *
   * @param league the {@link ApiLeague} to convert
   * @return the converted {@link League}
   */
  League toLeague(ApiLeague league);

  /**
   * Converts the given {@link ApiVenue} to a {@link Venue}.
   *
   * @param venue the {@link ApiVenue} to convert
   * @return the converted {@link Venue}
   */
  Venue toVenue(ApiVenue venue);
}
