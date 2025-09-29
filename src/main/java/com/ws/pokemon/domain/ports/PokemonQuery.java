package com.ws.pokemon.domain.ports;

import com.ws.pokemon.domain.model.PokemonRecord;

/**
 * Interface PokemonQuery.
 */
public interface PokemonQuery {

    /**
     * Method byName with parameters: String name.
     *
     * @param name String
     * @return PokemonRecord
     */
    PokemonRecord byName(String name);
}
