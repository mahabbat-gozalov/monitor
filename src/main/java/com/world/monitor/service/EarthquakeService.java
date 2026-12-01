package com.world.monitor.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.world.monitor.client.UsgsClient;
import com.world.monitor.dto.EarthquakeResponse;
import com.world.monitor.dto.usgs.UsgsEarthquakeResponse;
import com.world.monitor.mapper.EarthquakeMapper;

@Service
public class EarthquakeService {

    private final UsgsClient usgsClient;
    private final EarthquakeMapper earthquakeMapper;
    private final EarthquakeCacheService cacheService;

    public EarthquakeService(UsgsClient usgsClient, EarthquakeMapper earthquakeMapper,
            EarthquakeCacheService cacheService) {
        this.usgsClient = usgsClient;
        this.earthquakeMapper = earthquakeMapper;
        this.cacheService = cacheService;
    }

    public void updateEarthquakes() {
        UsgsEarthquakeResponse response = usgsClient.getEarthquakes();
        if (response == null || response.features() == null) {
            return;
        }

        List<EarthquakeResponse> earthquakes = response.features().stream()
                .filter(Objects::nonNull)
                .map(earthquakeMapper::toResponse)
                .filter(Objects::nonNull)
                .toList();

        cacheService.updateCache(earthquakes);
    }

    public List<EarthquakeResponse> getEarthquakes() {
        return cacheService.getEarthquakes();
    }
}
