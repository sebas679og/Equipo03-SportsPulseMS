package com.sportspulse.fixtures.integration.football.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;

/**
 * Represents the response from the API for a fixtures request.
 *
 * @param get The request type.
 * @param parameters The parameters used in the request.
 * @param errors Any errors that occurred during the request.
 * @param results The number of results returned.
 * @param paging Paging information for the results.
 * @param response The list of fixture data.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiFixtureResponse(
    String get,
    JsonNode parameters,
    JsonNode errors,
    int results,
    ApiPaging paging,
    List<ApiFixtureData> response) {}
