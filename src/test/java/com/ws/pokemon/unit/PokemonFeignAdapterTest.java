package com.ws.pokemon.unit;

import com.ws.pokemon.infrastructure.feign.PokeApiClient;
import com.ws.pokemon.infrastructure.feign.PokemonFeignAdapter;
import com.ws.pokemon.infrastructure.feign.dto.PokemonApiResponse;
import com.ws.pokemon.domain.model.PokemonRecord;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Class PokemonFeignAdapterTest.
 */
class PokemonFeignAdapterTest {

	/**
	 * Method mapsApiResponseToDomainRecord with no parameters.
	 */
	@Test
	void mapsApiResponseToDomainRecord() {
		PokeApiClient client = Mockito.mock(PokeApiClient.class);
		
		PokemonFeignAdapter adapter = new PokemonFeignAdapter(client);
		
		PokemonApiResponse response = new PokemonApiResponse(25, "pikachu", 112,
				List.of(new PokemonApiResponse.AbilityWrapper(Map.of("name", "static"))),
				List.of(new PokemonApiResponse.HeldItem(Map.of("name", "oran-berry"))),
				"https://pokeapi.co/api/v2/pokemon/25/encounters");
		Mockito.when(client.getPokemon("pikachu")).thenReturn(response);
		PokemonRecord pokemonResponse = adapter.byName("pikachu");
		
		assertAll(() -> assertEquals(25, pokemonResponse.id()), 
				() -> assertEquals("pikachu", pokemonResponse.name()),
				() -> assertEquals(112, pokemonResponse.baseExperience()),
				() -> assertEquals(List.of("static"), pokemonResponse.abilities()),
				() -> assertEquals(List.of("oran-berry"), pokemonResponse.heldItems()),
				() -> assertTrue(pokemonResponse.locationAreaEncounters().contains("/encounters")));
	}

	/**
	 * Method mapsApiResponseToDomainRecordNull_Test with no parameters.
	 */
	@Test
	void mapsApiResponseToDomainRecordNull_Test() {

		PokeApiClient client = Mockito.mock(PokeApiClient.class);
		PokemonFeignAdapter adapter = new PokemonFeignAdapter(client);
		PokemonApiResponse response = new PokemonApiResponse(25, "pikachu", 112,
				List.of(new PokemonApiResponse.AbilityWrapper(Map.of("name", "static"))), null,
				"https://pokeapi.co/api/v2/pokemon/25/encounters");
		Mockito.when(client.getPokemon("pikachu")).thenReturn(response);

		PokemonRecord pokemonResponse = adapter.byName("pikachu");

		assertAll(() -> assertEquals(25, pokemonResponse.id()), 
				() -> assertEquals("pikachu", pokemonResponse.name()),
				() -> assertEquals(112, pokemonResponse.baseExperience()),
				() -> assertEquals(List.of("static"), pokemonResponse.abilities()),
				() -> assertEquals(List.of(), pokemonResponse.heldItems()),
				() -> assertTrue(pokemonResponse.locationAreaEncounters().contains("/encounters")));
	}
}
