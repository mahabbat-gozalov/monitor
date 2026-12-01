package com.world.monitor.dto.usgs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EarthquakeFeature(
        String type,
        EarthquakeProperties properties,
        EarthquakeGeometry geometry,
        String id
) {}
