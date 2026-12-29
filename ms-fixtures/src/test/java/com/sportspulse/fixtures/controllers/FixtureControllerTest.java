package com.sportspulse.fixtures.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.sportspulse.fixtures.dtos.requests.FixturesQueryParamsRequest;
import com.sportspulse.fixtures.dtos.responses.fixtures.FixturesResponse;
import com.sportspulse.fixtures.services.FixtureService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class FixtureControllerTest {

  @Test
  void returnsFixturesResponseWithOkStatus() {
    FixtureService service = mock(FixtureService.class);
    FixturesQueryParamsRequest queryParams = FixturesQueryParamsRequest.builder().build();
    FixturesResponse expected = FixturesResponse.builder().data(List.of()).build();
    when(service.getFixtures(queryParams)).thenReturn(expected);

    FixtureController controller = new FixtureController(service);
    ResponseEntity<FixturesResponse> response = controller.getFixtures(queryParams);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isSameAs(expected);
    verify(service).getFixtures(queryParams);
  }
}
