package com.world.monitor.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.world.monitor.service.EarthquakeService;

@Component
@ConditionalOnProperty(name = "app.scheduling.enabled", havingValue = "true", matchIfMissing = true)
public class EarthquakeScheduler {

    private static final Logger log = LoggerFactory.getLogger(EarthquakeScheduler.class);

    private final EarthquakeService earthquakeService;

    public EarthquakeScheduler(EarthquakeService earthquakeService) {
        this.earthquakeService = earthquakeService;
    }

    @Scheduled(fixedDelay = 10_000L)
    public void fetchEarthquakeData() {
        try {
            earthquakeService.updateEarthquakes();
        } catch (Exception ex) {
            log.error("Failed to fetch earthquake data from USGS", ex);
        }
    }
}
