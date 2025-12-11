package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Team(
        int id,
        String name,
        String short_name,
        float strength
) {}

