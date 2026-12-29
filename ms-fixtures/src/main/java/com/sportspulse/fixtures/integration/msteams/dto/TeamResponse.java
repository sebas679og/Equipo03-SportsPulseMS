package com.sportspulse.fixtures.integration.msteams.dto;

/**
 * Data Transfer Object for Team response.
 *
 * @param id the unique identifier of the team
 * @param name the name of the team
 * @param logo the logo URL of the team
 */
public record TeamResponse(int id, String name, String logo) {}
