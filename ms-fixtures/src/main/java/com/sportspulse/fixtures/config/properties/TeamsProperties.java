package com.sportspulse.fixtures.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/** Properties for configuring the MS Teams integration. */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "sportspulse.fixtures.services.teams")
public class TeamsProperties implements WebClientTimeoutProperties {
  /** Base URL for the MS Teams API. */
  private String baseUrl;

  /** API key for authenticating with the MS Teams API. */
  private String apiKey;

  /** Timeout in milliseconds for establishing a connection to the MS Teams API. */
  private long connectTimeoutMs;

  /** Timeout in milliseconds for reading data from the MS Teams API. */
  private long readTimeoutMs;

  /** Timeout in milliseconds for writing data to the MS Teams API. */
  private long writeTimeoutMs;

  /** Memory size for caching or buffering data from the MS Teams API. */
  private int memorySize;
}
