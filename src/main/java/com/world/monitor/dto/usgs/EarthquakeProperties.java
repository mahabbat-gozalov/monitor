package com.world.monitor.dto.usgs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EarthquakeProperties(
        Double mag,
        String place,
        Long time,
        Long updated,
        String url,
        String alert,
        Integer tsunami,
        Integer sig,
        String magType,
        String title
) {}
