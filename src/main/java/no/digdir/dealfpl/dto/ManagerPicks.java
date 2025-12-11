package no.digdir.dealfpl.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ManagerPicks(
        @JsonProperty("active_chip") String activeChip,
        @JsonProperty("automatic_subs") List<AutomaticSub> automaticSubs,
        @JsonProperty("entry_history") EntryHistory entryHistory,
        List<Pick> picks
) {}


