package com.world.monitor.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.world.monitor.dto.EarthquakeResponse;
import com.world.monitor.service.EarthquakeService;

@RestController
@RequestMapping("/earthquakes")
public class EarthquakeController {

    private final EarthquakeService earthquakeService;

    public EarthquakeController(EarthquakeService earthquakeService) {
        this.earthquakeService = earthquakeService;
    }

    @GetMapping
    public ResponseEntity<List<EarthquakeResponse>> get() {
        return ResponseEntity.ok(earthquakeService.getEarthquakes());
    }
}
