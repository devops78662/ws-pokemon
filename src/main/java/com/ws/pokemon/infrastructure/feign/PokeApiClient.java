package com.ws.pokemon.infrastructure.feign;

import com.ws.pokemon.infrastructure.feign.dto.PokemonApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Interface PokeApiClient.
 */
@FeignClient(name = "pokeapi", url = "${app.pokemon.uri}")
public interface PokeApiClient {

    /**
     * Method getPokemon with parameters: String name.
     *
     * @param name String
     * @return PokemonApiResponse
     */
    @GetMapping("${app.pokemon.url}")
    PokemonApiResponse getPokemon(@PathVariable("name") String name);
}
