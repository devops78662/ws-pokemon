package com.ws.pokemon.application;

import org.springframework.stereotype.Service;
import com.ws.pokemon.domain.model.PokemonRecord;
import com.ws.pokemon.domain.ports.PokemonQuery;

/**
 * Class PokemonService.
 */
@Service
public class PokemonService {

    /**
     * Field query of type PokemonQuery.
     */
    private final PokemonQuery query;

    /**
     * Constructor of PokemonService.
     *
     * @param query PokemonQuery
     */
    public PokemonService(PokemonQuery query) {
        this.query = query;
    }

    /**
     * Method get with parameters: String name.
     *
     * @param name String
     * @return PokemonRecord
     */
    public PokemonRecord get(String name) {
        return query.byName(name);
    }
}
