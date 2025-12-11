package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EntryHistory(
        int event,
        int points,
        @JsonProperty("total_points") int totalPoints,
        int rank,
        @JsonProperty("overall_rank") int overallRank,
        int bank,
        int value,
        @JsonProperty("event_transfers") int eventTransfers,
        @JsonProperty("event_transfers_cost") int eventTransfersCost,
        @JsonProperty("points_on_bench") int pointsOnBench
) {}

