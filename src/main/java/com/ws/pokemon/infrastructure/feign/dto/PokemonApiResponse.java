package com.ws.pokemon.infrastructure.feign.dto;

import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Record PokemonApiResponse.
 */
public record PokemonApiResponse(int id, String name, @JsonProperty("base_experience") int baseExperience, List<AbilityWrapper> abilities, @JsonProperty("held_items") List<HeldItem> heldItems, @JsonProperty("location_area_encounters") String locationAreaEencounters) {

    /**
     * Record AbilityWrapper.
     */
    public record AbilityWrapper(Map<String, Object> ability) {
    }

    /**
     * Record HeldItem.
     */
    public record HeldItem(Map<String, Object> item) {
    }
}
