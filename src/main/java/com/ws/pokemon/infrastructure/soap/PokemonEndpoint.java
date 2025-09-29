package com.ws.pokemon.infrastructure.soap;

import com.ws.pokemon.application.PokemonService;
import com.ws.pokemon.domain.model.PokemonRecord;
import com.ws.pokemon.infrastructure.soap.schema.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

/**
 * Class PokemonEndpoint.
 */
@Slf4j
@Endpoint
@RequiredArgsConstructor
public class PokemonEndpoint {

    /**
     * Field NAMESPACE_URI of type String.
     */
    private static final String NAMESPACE_URI = "http://pokeapi.co/ws-pokemon";

    /**
     * Field pokemonService of type PokemonService.
     */
    private final PokemonService pokemonService;

    /**
     * Method getAbilitiesByPokemon with parameters: PokemonNameRequest request.
     *
     * @param request PokemonNameRequest
     * @return GetAbilitiesResponse
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAbilitiesRequest")
    @ResponsePayload
    public GetAbilitiesResponse getAbilitiesByPokemon(@RequestPayload PokemonNameRequest request) {
        GetAbilitiesResponse response = new GetAbilitiesResponse();
        PokemonRecord pokemonResponse = pokemonService.get(request.getName());
        response.getAbilities().addAll(pokemonResponse.abilities());
        return response;
    }

    /**
     * Method getBaseExperienceByPokemon with parameters: PokemonNameRequest request.
     *
     * @param request PokemonNameRequest
     * @return GetBaseExperienceResponse
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBaseExperienceRequest")
    @ResponsePayload
    public GetBaseExperienceResponse getBaseExperienceByPokemon(@RequestPayload PokemonNameRequest request) {
        GetBaseExperienceResponse response = new GetBaseExperienceResponse();
        PokemonRecord pokemonResponse = pokemonService.get(request.getName());
        response.setBaseExperience(String.valueOf(pokemonResponse.baseExperience()));
        return response;
    }

    /**
     * Method getHeldItemsByPokemon with parameters: PokemonNameRequest request.
     *
     * @param request PokemonNameRequest
     * @return GetHeldItemsResponse
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getHeldItemsRequest")
    @ResponsePayload
    public GetHeldItemsResponse getHeldItemsByPokemon(@RequestPayload PokemonNameRequest request) {
        GetHeldItemsResponse response = new GetHeldItemsResponse();
        PokemonRecord pokemonResponse = pokemonService.get(request.getName());
        response.getItems().addAll(pokemonResponse.heldItems());
        return response;
    }

    /**
     * Method getIdByPokemon with parameters: PokemonNameRequest request.
     *
     * @param request PokemonNameRequest
     * @return GetIdResponse
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getIdRequest")
    @ResponsePayload
    public GetIdResponse getIdByPokemon(@RequestPayload PokemonNameRequest request) {
        GetIdResponse response = new GetIdResponse();
        PokemonRecord pokemonResponse = pokemonService.get(request.getName());
        response.setId(pokemonResponse.id());
        return response;
    }

    /**
     * Method getNameByPokemon with parameters: PokemonNameRequest request.
     *
     * @param request PokemonNameRequest
     * @return GetNameResponse
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getNameRequest")
    @ResponsePayload
    public GetNameResponse getNameByPokemon(@RequestPayload PokemonNameRequest request) {
        GetNameResponse response = new GetNameResponse();
        PokemonRecord pokemonResponse = pokemonService.get(request.getName());
        response.setName(pokemonResponse.name());
        return response;
    }

    /**
     * Method getLocationAreaEncountersByPokemon with parameters: PokemonNameRequest request.
     *
     * @param request PokemonNameRequest
     * @return GetLocationAreaEncountersResponse
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getLocationAreaEncountersRequest")
    @ResponsePayload
    public GetLocationAreaEncountersResponse getLocationAreaEncountersByPokemon(@RequestPayload PokemonNameRequest request) {
        GetLocationAreaEncountersResponse response = new GetLocationAreaEncountersResponse();
        PokemonRecord pokemonResponse = pokemonService.get(request.getName());
        response.setLocationAreaEncounters(pokemonResponse.locationAreaEncounters());
        return response;
    }
}
