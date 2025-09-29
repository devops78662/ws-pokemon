package com.ws.pokemon.bdd;

import com.ws.pokemon.application.PokemonService;
import com.ws.pokemon.domain.model.PokemonRecord;
import com.ws.pokemon.domain.ports.PokemonQuery;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import java.util.*;

/**
 * Class PokemonSteps.
 */
public class PokemonSteps {

    /**
     * Field service of type PokemonService.
     */
    private PokemonService service;

    /**
     * Field result of type PokemonRecord.
     */
    private PokemonRecord result;

    /**
     * Field fakeDb of type Map<String, PokemonRecord>.
     */
    private final Map<String, PokemonRecord> fakeDb = new HashMap<>();

    /**
     * Method el_pokemon_existe with parameters: String name.
     *
     * @param name String
     */
    @Given("el pokemon {string} existe")
    public void el_pokemon_existe(String name) {
        // DB fake para escenarios
        fakeDb.put("pikachu", new PokemonRecord(25, "pikachu", 112, List.of("static"), List.of("oran-berry"), "loc"));
        fakeDb.put("bulbasaur", new PokemonRecord(1, "bulbasaur", 64, List.of("overgrow"), List.of(), "loc2"));
        fakeDb.put("charizard", new PokemonRecord(6, "charizard", 240, List.of("blaze"), List.of("charcoal"), "loc3"));
        PokemonQuery q = n -> fakeDb.get(n.toLowerCase());
        service = new PokemonService(q);
        Assertions.assertNotNull(fakeDb.get(name.toLowerCase()), "Pokemon no encontrado en fake DB");
    }

    /**
     * Method consulto_su_nombre with no parameters.
     */
    @When("consulto su nombre")
    public void consulto_su_nombre() {
        this.result = service.get("pikachu");
    }

    /**
     * Method busco_el_pokemon with parameters: String name.
     *
     * @param name String
     */
    @When("busco el pokemon {string}")
    public void busco_el_pokemon(String name) {
        this.result = service.get(name);
    }

    /**
     * Method debe_ser with parameters: String esperado.
     *
     * @param esperado String
     */
    @Then("debe ser {string}")
    public void debe_ser(String esperado) {
        Assertions.assertEquals(esperado, result.name());
    }

    /**
     * Method su_id_debe_ser with parameters: Integer id.
     *
     * @param id Integer
     */
    @Then("su id debe ser {int}")
    public void su_id_debe_ser(Integer id) {
        Assertions.assertEquals(id.intValue(), result.id());
    }

    /**
     * Method su_base_experience_debe_ser with parameters: Integer base.
     *
     * @param base Integer
     */
    @Then("su baseExperience debe ser {int}")
    public void su_base_experience_debe_ser(Integer base) {
        Assertions.assertEquals(base.intValue(), result.baseExperience());
    }

    /**
     * Method debe_tener_la_habilidad with parameters: String habilidad.
     *
     * @param habilidad String
     */
    @Then("debe tener la habilidad {string}")
    public void debe_tener_la_habilidad(String habilidad) {
        Assertions.assertTrue(result.abilities().contains(habilidad));
    }

    /**
     * Method debe_tener_el_item with parameters: String item.
     *
     * @param item String
     */
    @Then("debe tener el item {string}")
    public void debe_tener_el_item(String item) {
        Assertions.assertTrue(result.heldItems().contains(item));
    }

    /**
     * Method no_debe_tener_items with no parameters.
     */
    @Then("no debe tener items")
    public void no_debe_tener_items() {
        Assertions.assertTrue(result.heldItems().isEmpty());
    }
}
