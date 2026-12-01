package com.world.monitor.dto.usgs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UsgsMetadata(
        Long generated,
        String url,
        String title,
        Integer status,
        String api,
        Integer count
) {}
