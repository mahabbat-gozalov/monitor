package com.world.monitor.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.world.monitor.client.UsgsClient;
import com.world.monitor.dto.EarthquakeResponse;
import com.world.monitor.dto.usgs.EarthquakeFeature;
import com.world.monitor.dto.usgs.EarthquakeGeometry;
import com.world.monitor.dto.usgs.EarthquakeProperties;
import com.world.monitor.dto.usgs.UsgsEarthquakeResponse;
import com.world.monitor.dto.usgs.UsgsMetadata;
import com.world.monitor.mapper.EarthquakeMapper;

class EarthquakeServiceTest {

    @Test
    void updatesCacheFromUsgsResponse() {
        UsgsClient usgsClient = mock(UsgsClient.class);
        EarthquakeMapper mapper = new EarthquakeMapper();
        EarthquakeCacheService cacheService = new EarthquakeCacheService();
        EarthquakeService service = new EarthquakeService(usgsClient, mapper, cacheService);

        EarthquakeFeature feature = new EarthquakeFeature(
                "Feature",
                new EarthquakeProperties(4.5, "Pacific", 1700000000000L, 1700000001000L,
                        null, "yellow", 0, 312, "mb", "M 4.5"),
                new EarthquakeGeometry("Point", List.of(140.0, 35.0, 10.0)),
                "eq1");
        UsgsEarthquakeResponse feed = new UsgsEarthquakeResponse(
                "FeatureCollection",
                new UsgsMetadata(1700000002000L, null, "USGS", 200, "1.14.1", 1),
                List.of(feature));

        when(usgsClient.getEarthquakes()).thenReturn(feed);

        service.updateEarthquakes();

        List<EarthquakeResponse> cached = service.getEarthquakes();
        assertThat(cached).hasSize(1);
        assertThat(cached.get(0).id()).isEqualTo("eq1");
        assertThat(cached.get(0).magnitude()).isEqualTo(4.5);
    }

    @Test
    void keepsExistingCacheWhenResponseIsNull() {
        UsgsClient usgsClient = mock(UsgsClient.class);
        EarthquakeMapper mapper = new EarthquakeMapper();
        EarthquakeCacheService cacheService = new EarthquakeCacheService();
        EarthquakeService service = new EarthquakeService(usgsClient, mapper, cacheService);

        cacheService.updateCache(List.of(
                new EarthquakeResponse("existing", 3.0, "Loc", 1L, 0.0, 0.0, 5.0, null, 10, false)));
        when(usgsClient.getEarthquakes()).thenReturn(null);

        service.updateEarthquakes();

        assertThat(service.getEarthquakes()).hasSize(1);
        assertThat(service.getEarthquakes().get(0).id()).isEqualTo("existing");
    }
}
