package com.world.monitor.service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.stereotype.Service;

import com.world.monitor.dto.EarthquakeResponse;

@Service
public class EarthquakeCacheService {

    private final AtomicReference<List<EarthquakeResponse>> cache = new AtomicReference<>(List.of());

    public void updateCache(List<EarthquakeResponse> earthquakes) {
        if (earthquakes == null) {
            cache.set(List.of());
            return;
        }
        List<EarthquakeResponse> snapshot = earthquakes.stream()
                .filter(Objects::nonNull)
                .toList();
        cache.set(snapshot);
    }

    public List<EarthquakeResponse> getEarthquakes() {
        return cache.get();
    }
}
