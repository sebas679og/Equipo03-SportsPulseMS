package com.sportspulse.fixtures.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "sportspulse.fixtures.services.teams")
public class TeamsProperties implements WebClientTimeoutProperties {
    private String baseUrl;
    private String apiKey;
    private long connectTimeoutMs;
    private long readTimeoutMs;
    private long writeTimeoutMs;
    private int memorySize;
}

