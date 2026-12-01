package com.world.monitor.dto;

public record EarthquakeResponse(
        String id,
        Double magnitude,
        String location,
        Long occurredAt,
        Double longitude,
        Double latitude,
        Double depth,
        String alert,
        Integer significance,
        Boolean tsunami) {

}
