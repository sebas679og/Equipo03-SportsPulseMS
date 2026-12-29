package com.sportspulse.fixtures.config.constants;

public final class ApiPaths {

    private ApiPaths() {}

    /**
     * AuthService Defines API endpoint paths related to the authentication service. Provides
     * constants to ensure consistency when building requests.
     */
    public static final class AuthService {
        public static final String VALIDATE_TOKEN = "/api/auth/validate";
    }

    /** MsTeams Defines endpoint paths for the internal teams service integration. */
    public static final class MsTeams {
        public static final String TEAM_BY_ID = "/api/teams/{teamId}";
    }

    /** Fixtures Defines API endpoint paths related to standings services. */
    public static final class Fixtures {
        public static final String ACTUATOR_HEALTH = "/actuator/health";
        public static final String FIXTURES = "/api/fixtures";
    }


    /** API documentation endpoints. */
    public static final class Docs {
        public static final String SWAGGER_UI = "/swagger-ui/**";
        public static final String API_DOCS = "/v3/api-docs/**";
    }
}
