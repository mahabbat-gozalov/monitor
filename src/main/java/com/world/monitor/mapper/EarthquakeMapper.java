package com.world.monitor.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.world.monitor.dto.EarthquakeResponse;
import com.world.monitor.dto.usgs.EarthquakeFeature;
import com.world.monitor.dto.usgs.EarthquakeGeometry;
import com.world.monitor.dto.usgs.EarthquakeProperties;

@Component
public class EarthquakeMapper {

    public EarthquakeResponse toResponse(EarthquakeFeature feature) {
        if (feature == null) {
            return null;
        }

        EarthquakeProperties properties = feature.properties();
        EarthquakeGeometry geometry = feature.geometry();
        List<Double> coordinates = geometry != null ? geometry.coordinates() : null;

        Double longitude = coordinates != null && !coordinates.isEmpty() ? coordinates.get(0) : null;
        Double latitude = coordinates != null && coordinates.size() > 1 ? coordinates.get(1) : null;
        Double depth = coordinates != null && coordinates.size() > 2 ? coordinates.get(2) : null;

        return new EarthquakeResponse(
                feature.id(),
                properties != null ? properties.mag() : null,
                properties != null ? properties.place() : null,
                properties != null ? properties.time() : null,
                longitude,
                latitude,
                depth,
                properties != null ? properties.alert() : null,
                properties != null ? properties.sig() : null,
                properties == null || properties.tsunami() == null
                        ? null
                        : properties.tsunami() == 1);
    }
}
