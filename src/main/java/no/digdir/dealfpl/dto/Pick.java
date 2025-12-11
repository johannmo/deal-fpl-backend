package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Pick(
        int element,       // player ID
        int position,
        int multiplier,
        boolean is_captain,
        boolean is_vice_captain
) {}

