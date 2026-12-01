package com.world.monitor.scheduler;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

import com.world.monitor.service.EarthquakeService;

class EarthquakeSchedulerTest {

    @Test
    void delegatesUpdateToService() {
        EarthquakeService service = mock(EarthquakeService.class);
        EarthquakeScheduler scheduler = new EarthquakeScheduler(service);

        scheduler.fetchEarthquakeData();

        verify(service).updateEarthquakes();
    }

    @Test
    void swallowsTransientExceptionsDuringScheduledFetch() {
        EarthquakeService service = mock(EarthquakeService.class);
        doThrow(new RuntimeException("USGS unavailable")).when(service).updateEarthquakes();
        EarthquakeScheduler scheduler = new EarthquakeScheduler(service);

        assertThatCode(scheduler::fetchEarthquakeData).doesNotThrowAnyException();
    }
}
