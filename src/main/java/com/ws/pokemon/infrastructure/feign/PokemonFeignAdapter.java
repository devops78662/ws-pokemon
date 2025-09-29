package com.ws.pokemon.infrastructure.feign;

import com.google.gson.Gson;
import com.ws.pokemon.domain.model.PokemonRecord;
import com.ws.pokemon.domain.ports.PokemonQuery;
import com.ws.pokemon.infrastructure.feign.dto.PokemonApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Class PokemonFeignAdapter.
 */
@Slf4j
@Service
public class PokemonFeignAdapter implements PokemonQuery {

    /**
     * Field client of type PokeApiClient.
     */
    private final PokeApiClient client;

    /**
     * Constructor of PokemonFeignAdapter.
     *
     * @param client PokeApiClient
     */
    public PokemonFeignAdapter(PokeApiClient client) {
        this.client = client;
    }

    /**
     * Method byName with parameters: String name.
     *
     * @param name String
     * @return PokemonRecord
     */
    @Override
    public PokemonRecord byName(String name) {
        log.info("Entro a consultar el API de Pokemon V2");
        PokemonApiResponse r = client.getPokemon(name.toLowerCase());
        log.info("respuesta feign: {}", new Gson().toJson(r));
        List<String> abilities = r.abilities().stream().map(a -> a.ability().get("name").toString()).toList();
        List<String> held = r.heldItems() == null ? List.of() : r.heldItems().stream().map(i -> i.item().get("name").toString()).toList();
        return new PokemonRecord(r.id(), r.name(), r.baseExperience(), abilities, held, r.locationAreaEencounters());
    }
}
