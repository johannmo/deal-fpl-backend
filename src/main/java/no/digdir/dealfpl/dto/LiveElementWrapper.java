package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LiveElementWrapper(
        int id,
        LiveStats stats
) {}

