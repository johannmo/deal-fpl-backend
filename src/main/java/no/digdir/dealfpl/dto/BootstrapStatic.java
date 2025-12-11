package no.digdir.dealfpl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BootstrapStatic(
        List<Element> elements,
        List<Team> teams,
        List<ElementType> element_types
) {}

