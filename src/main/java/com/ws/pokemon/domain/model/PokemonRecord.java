package com.ws.pokemon.domain.model;

import java.util.List;

/**
 * Record PokemonRecord.
 */
public record PokemonRecord(int id, String name, int baseExperience, List<String> abilities, List<String> heldItems, String locationAreaEncounters) {
}
