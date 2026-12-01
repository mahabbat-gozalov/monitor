package com.world.monitor.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.world.monitor.dto.EarthquakeResponse;
import com.world.monitor.dto.usgs.EarthquakeFeature;
import com.world.monitor.dto.usgs.EarthquakeGeometry;
import com.world.monitor.dto.usgs.EarthquakeProperties;

class EarthquakeMapperTest {

    private final EarthquakeMapper mapper = new EarthquakeMapper();

    @Test
    void mapsCompleteFeature() {
        EarthquakeFeature feature = new EarthquakeFeature(
                "Feature",
                new EarthquakeProperties(5.2, "10km S of Test", 1700000000000L, 1700000005000L,
                        "https://example.com", "green", 1, 400, "ml", "M 5.2 - 10km S of Test"),
                new EarthquakeGeometry("Point", List.of(-120.5, 35.2, 12.3)),
                "us1000test");

        EarthquakeResponse response = mapper.toResponse(feature);

        assertThat(response.id()).isEqualTo("us1000test");
        assertThat(response.magnitude()).isEqualTo(5.2);
        assertThat(response.location()).isEqualTo("10km S of Test");
        assertThat(response.occurredAt()).isEqualTo(1700000000000L);
        assertThat(response.longitude()).isEqualTo(-120.5);
        assertThat(response.latitude()).isEqualTo(35.2);
        assertThat(response.depth()).isEqualTo(12.3);
        assertThat(response.alert()).isEqualTo("green");
        assertThat(response.significance()).isEqualTo(400);
        assertThat(response.tsunami()).isTrue();
    }

    @Test
    void handlesMissingGeometryAndPropertiesSafely() {
        EarthquakeFeature feature = new EarthquakeFeature("Feature", null, null, "us-null");

        EarthquakeResponse response = mapper.toResponse(feature);

        assertThat(response.id()).isEqualTo("us-null");
        assertThat(response.magnitude()).isNull();
        assertThat(response.longitude()).isNull();
        assertThat(response.latitude()).isNull();
        assertThat(response.depth()).isNull();
        assertThat(response.tsunami()).isNull();
    }

    @Test
    void handlesPartialCoordinatesSafely() {
        EarthquakeFeature feature = new EarthquakeFeature(
                "Feature",
                new EarthquakeProperties(2.1, "Somewhere", 1700000000000L, null, null, null, 0, 50, "ml", null),
                new EarthquakeGeometry("Point", List.of(10.0)),
                "us-partial");

        EarthquakeResponse response = mapper.toResponse(feature);

        assertThat(response.longitude()).isEqualTo(10.0);
        assertThat(response.latitude()).isNull();
        assertThat(response.depth()).isNull();
        assertThat(response.tsunami()).isFalse();
    }
}
