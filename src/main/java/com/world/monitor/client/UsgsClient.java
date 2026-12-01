package com.world.monitor.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.world.monitor.dto.usgs.UsgsEarthquakeResponse;

@FeignClient(
        name = "usgs",
        url = "${usgs.api.base-url:https://earthquake.usgs.gov}"
)
public interface UsgsClient {

    @GetMapping("/earthquakes/feed/v1.0/summary/all_day.geojson")
    UsgsEarthquakeResponse getEarthquakes();

}