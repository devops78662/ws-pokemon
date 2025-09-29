package com.ws.pokemon.unit;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import com.ws.pokemon.application.PokemonService;
import com.ws.pokemon.domain.model.PokemonRecord;
import com.ws.pokemon.domain.ports.PokemonQuery;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Class PokemonServiceTest.
 */
class PokemonServiceTest {

    /**
     * Method returnsPokemon with no parameters.
     */
    @Test
    void returnsPokemon() {
        PokemonQuery q = Mockito.mock(PokemonQuery.class);
        Mockito.when(q.byName("pikachu")).thenReturn(new PokemonRecord(25, "pikachu", 112, List.of("static"), List.of(), "loc"));
        PokemonService s = new PokemonService(q);
        assertEquals(25, s.get("pikachu").id());
    }
}
