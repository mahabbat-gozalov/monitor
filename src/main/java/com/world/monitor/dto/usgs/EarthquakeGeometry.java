package com.world.monitor.dto.usgs;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EarthquakeGeometry(
        String type,
        List<Double> coordinates
) {}