package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LiveStats(
        int total_points,
        int minutes,
        int goals_scored,
        int assists,
        int clean_sheets,
        int goals_conceded
) {}

