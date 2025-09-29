//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v4.0.6
// Visite https://eclipse-ee4j.github.io/jaxb-ri
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen.
//
package com.ws.pokemon.infrastructure.soap.schema;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.ToString;

/**
 * &lt;p&gt;Clase Java para anonymous complex type.&lt;/p&gt;
 *
 * &lt;p&gt;El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.&lt;/p&gt;
 *
 * &lt;pre&gt;{&#064;code
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="base_experience" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * }&lt;/pre&gt;
 */
@ToString
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "baseExperience" })
@XmlRootElement(name = "getBaseExperienceResponse")
public class GetBaseExperienceResponse {

    /**
     * Field baseExperience of type String.
     */
    @XmlElement(name = "base_experience", required = true)
    protected String baseExperience;

    /**
     * Obtiene el valor de la propiedad baseExperience.
     *
     * @return
     *     possible object is
     *     {@link String }
     */
    public String getBaseExperience() {
        return baseExperience;
    }

    /**
     * Define el valor de la propiedad baseExperience.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     */
    public void setBaseExperience(String value) {
        this.baseExperience = value;
    }
}
