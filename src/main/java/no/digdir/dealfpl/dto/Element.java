package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Element(
        int id,
        String web_name,
        int team,
        int element_type,
        float now_cost,
        int total_points,
        float minutes,
        float selected_by_percent
) {}
