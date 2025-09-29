package com.ws.pokemon.unit;

import com.ws.pokemon.application.PokemonService;
import com.ws.pokemon.domain.model.PokemonRecord;
import com.ws.pokemon.infrastructure.soap.PokemonEndpoint;
import com.ws.pokemon.infrastructure.soap.schema.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Class PokemonEndpointTest.
 */
class PokemonEndpointTest {

    /**
     * Method returnsAllSoapFields with no parameters.
     */
    @Test
    void returnsAllSoapFields() {
        PokemonService service = Mockito.mock(PokemonService.class);
        Mockito.when(service.get("pikachu")).thenReturn(new PokemonRecord(25, "pikachu", 112, List.of("static"), List.of("oran-berry"), "loc-url"));
        PokemonEndpoint endpoint = new PokemonEndpoint(service);
        PokemonNameRequest req = new PokemonNameRequest();
        req.setName("pikachu");
        GetIdResponse id = endpoint.getIdByPokemon(req);
        assertEquals(25, id.getId());
        GetNameResponse name = endpoint.getNameByPokemon(req);
        assertEquals("pikachu", name.getName());
        GetBaseExperienceResponse base = endpoint.getBaseExperienceByPokemon(req);
        assertEquals("112", base.getBaseExperience());
        GetAbilitiesResponse abilities = endpoint.getAbilitiesByPokemon(req);
        assertEquals(List.of("static"), abilities.getAbilities());
        GetHeldItemsResponse held = endpoint.getHeldItemsByPokemon(req);
        assertEquals(List.of("oran-berry"), held.getItems());
        GetLocationAreaEncountersResponse loc = endpoint.getLocationAreaEncountersByPokemon(req);
        assertEquals("loc-url", loc.getLocationAreaEncounters());
    }
}
