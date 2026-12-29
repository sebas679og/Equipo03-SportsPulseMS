package com.sportspulse.fixtures.config.constants;

/**
 * ApiPaths centralizes and defines all API endpoint paths used in the application. It provides a
 * structured way to manage and access these paths, ensuring consistency and ease of maintenance.
 */
public final class ApiPaths {

  private ApiPaths() {}

  /**
   * AuthService Defines API endpoint paths related to the authentication service. Provides
   * constants to ensure consistency when building requests.
   */
  public static final class AuthService {
    /** Endpoint to validate user tokens. */
    public static final String VALIDATE_TOKEN = "/api/auth/validate";
  }

  /** MsTeams Defines endpoint paths for the internal teams service integration. */
  public static final class MsTeams {
    /** Endpoint to retrieve a team by its ID. */
    public static final String TEAM_BY_ID = "/api/teams/{teamId}";
  }

  /** Fixtures Defines API endpoint paths related to standings services. */
  public static final class Fixtures {
    /** Health check endpoint for the actuator. */
    public static final String ACTUATOR_HEALTH = "/actuator/health";

    /** Endpoint to retrieve fixtures. */
    public static final String FIXTURES = "/api/fixtures";
  }

  /** API documentation endpoints. */
  public static final class Docs {
    /** Swagger UI documentation. */
    public static final String SWAGGER_UI = "/swagger-ui/**";

    /** API documentation in JSON format. */
    public static final String API_DOCS = "/v3/api-docs/**";
  }
}
