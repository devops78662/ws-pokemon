//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v4.0.6
// Visite https://eclipse-ee4j.github.io/jaxb-ri
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen.
//
package com.ws.pokemon.infrastructure.soap.schema;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;

/**
 * This object contains factory methods for each
 * Java content interface and Java element interface
 * generated in the com.ws.pokemon.soap.schema package.
 * <p>An ObjectFactory allows you to programmatically
 * construct new instances of the Java representation
 * for XML content. The Java representation of XML
 * content can consist of schema derived interfaces
 * and classes representing the binding of schema
 * type definitions, element declarations and model
 * groups.  Factory methods for each of these are
 * provided in this class.
 */
@XmlRegistry
public class ObjectFactory {

    /**
     * Field _GetAbilitiesRequest_QNAME of type QName.
     */
    private static final QName _GetAbilitiesRequest_QNAME = new QName("http://pokeapi.co/ws-pokemon", "getAbilitiesRequest");

    /**
     * Field _GetBaseExperienceRequest_QNAME of type QName.
     */
    private static final QName _GetBaseExperienceRequest_QNAME = new QName("http://pokeapi.co/ws-pokemon", "getBaseExperienceRequest");

    /**
     * Field _GetIdRequest_QNAME of type QName.
     */
    private static final QName _GetIdRequest_QNAME = new QName("http://pokeapi.co/ws-pokemon", "getIdRequest");

    /**
     * Field _GetNameRequest_QNAME of type QName.
     */
    private static final QName _GetNameRequest_QNAME = new QName("http://pokeapi.co/ws-pokemon", "getNameRequest");

    /**
     * Field _GetLocationAreaEncountersRequest_QNAME of type QName.
     */
    private static final QName _GetLocationAreaEncountersRequest_QNAME = new QName("http://pokeapi.co/ws-pokemon", "getLocationAreaEncountersRequest");

    /**
     * Field _GetHeldItemsRequest_QNAME of type QName.
     */
    private static final QName _GetHeldItemsRequest_QNAME = new QName("http://pokeapi.co/ws-pokemon", "getHeldItemsRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ws.pokemon.soap.schema
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link PokemonNameRequest }
     *
     * @return
     *     the new instance of {@link PokemonNameRequest }
     */
    public PokemonNameRequest createPokemonNameRequest() {
        return new PokemonNameRequest();
    }

    /**
     * Create an instance of {@link GetAbilitiesResponse }
     *
     * @return
     *     the new instance of {@link GetAbilitiesResponse }
     */
    public GetAbilitiesResponse createGetAbilitiesResponse() {
        return new GetAbilitiesResponse();
    }

    /**
     * Create an instance of {@link GetBaseExperienceResponse }
     *
     * @return
     *     the new instance of {@link GetBaseExperienceResponse }
     */
    public GetBaseExperienceResponse createGetBaseExperienceResponse() {
        return new GetBaseExperienceResponse();
    }

    /**
     * Create an instance of {@link GetIdResponse }
     *
     * @return
     *     the new instance of {@link GetIdResponse }
     */
    public GetIdResponse createGetIdResponse() {
        return new GetIdResponse();
    }

    /**
     * Create an instance of {@link GetNameResponse }
     *
     * @return
     *     the new instance of {@link GetNameResponse }
     */
    public GetNameResponse createGetNameResponse() {
        return new GetNameResponse();
    }

    /**
     * Create an instance of {@link GetLocationAreaEncountersResponse }
     *
     * @return
     *     the new instance of {@link GetLocationAreaEncountersResponse }
     */
    public GetLocationAreaEncountersResponse createGetLocationAreaEncountersResponse() {
        return new GetLocationAreaEncountersResponse();
    }

    /**
     * Create an instance of {@link GetHeldItemsResponse }
     *
     * @return
     *     the new instance of {@link GetHeldItemsResponse }
     */
    public GetHeldItemsResponse createGetHeldItemsResponse() {
        return new GetHeldItemsResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://pokeapi.co/ws-pokemon", name = "getAbilitiesRequest")
    public JAXBElement<PokemonNameRequest> createGetAbilitiesRequest(PokemonNameRequest value) {
        return new JAXBElement<>(_GetAbilitiesRequest_QNAME, PokemonNameRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://pokeapi.co/ws-pokemon", name = "getBaseExperienceRequest")
    public JAXBElement<PokemonNameRequest> createGetBaseExperienceRequest(PokemonNameRequest value) {
        return new JAXBElement<>(_GetBaseExperienceRequest_QNAME, PokemonNameRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://pokeapi.co/ws-pokemon", name = "getIdRequest")
    public JAXBElement<PokemonNameRequest> createGetIdRequest(PokemonNameRequest value) {
        return new JAXBElement<>(_GetIdRequest_QNAME, PokemonNameRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://pokeapi.co/ws-pokemon", name = "getNameRequest")
    public JAXBElement<PokemonNameRequest> createGetNameRequest(PokemonNameRequest value) {
        return new JAXBElement<>(_GetNameRequest_QNAME, PokemonNameRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://pokeapi.co/ws-pokemon", name = "getLocationAreaEncountersRequest")
    public JAXBElement<PokemonNameRequest> createGetLocationAreaEncountersRequest(PokemonNameRequest value) {
        return new JAXBElement<>(_GetLocationAreaEncountersRequest_QNAME, PokemonNameRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PokemonNameRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://pokeapi.co/ws-pokemon", name = "getHeldItemsRequest")
    public JAXBElement<PokemonNameRequest> createGetHeldItemsRequest(PokemonNameRequest value) {
        return new JAXBElement<>(_GetHeldItemsRequest_QNAME, PokemonNameRequest.class, null, value);
    }
}
