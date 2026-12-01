package com.world.monitor.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.world.monitor.dto.EarthquakeResponse;
import com.world.monitor.service.EarthquakeService;

class EarthquakeControllerTest {

    @Test
    void returnsCachedEarthquakesOnce() {
        EarthquakeService service = mock(EarthquakeService.class);
        EarthquakeController controller = new EarthquakeController(service);
        List<EarthquakeResponse> expected = List.of(
                new EarthquakeResponse("id1", 4.1, "Test", 1700000000000L, 1.0, 2.0, 3.0, "green", 200, false));
        when(service.getEarthquakes()).thenReturn(expected);

        ResponseEntity<List<EarthquakeResponse>> response = controller.get();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(expected);
        verify(service, times(1)).getEarthquakes();
    }
}
