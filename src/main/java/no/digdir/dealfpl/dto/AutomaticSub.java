package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AutomaticSub(
        int entry,
        @JsonProperty("element_in") int elementIn,
        @JsonProperty("element_out") int elementOut,
        int event
) {}
