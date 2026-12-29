package com.sportspulse.fixtures;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import com.sportspulse.fixtures.stubs.ApiFootballFixtures;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

/**
 * Base class for integration tests, providing common setup and configuration using WireMock for
 * mocking external APIs.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureWebTestClient
public abstract class AbstractIntegrationTest {

  @RegisterExtension
  static WireMockExtension wireMockExtension =
      WireMockExtension.newInstance()
          .options(wireMockConfig().dynamicPort().usingFilesUnderClasspath("src/test/resources"))
          .build();

  protected ApiFootballFixtures fixturesStub;

  /**
   * Overrides properties for the test context, setting the base URL for the football fixtures API
   * to the WireMock server URL.
   *
   * @param registry the registry to which properties are added
   */
  @DynamicPropertySource
  static void overrideProperties(DynamicPropertyRegistry registry) {
    registry.add("sportspulse.fixtures.api.football.base-url", wireMockExtension::baseUrl);
  }

  /**
   * Sets up the test fixture by initializing the {@link ApiFootballFixtures} stub before each test.
   */
  @BeforeEach
  void setUpBase() {
    fixturesStub = new ApiFootballFixtures(wireMockExtension);
  }

  /** Resets the test fixture after each test, ensuring a clean state for subsequent tests. */
  @AfterEach
  void tearDown() {
    fixturesStub.reset();
  }
}
