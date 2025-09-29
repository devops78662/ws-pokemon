package com.ws.pokemon.infrastructure.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.config.annotation.EnableWs;

/**
 * Class SoapConfig.
 */
@Configuration
@EnableWs
public class SoapConfig {

    /**
     * Method messageDispatcherServlet with parameters: ApplicationContext context.
     *
     * @param context ApplicationContext
     * @return ServletRegistrationBean<MessageDispatcherServlet>
     */
    @Bean
    ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
        var servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    /**
     * Method defaultWsdl11Definition with parameters: XsdSchema pokemonSchema.
     *
     * @param pokemonSchema XsdSchema
     * @return DefaultWsdl11Definition
     */
    @Bean(name = "pokemon")
    DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema pokemonSchema) {
        var wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("PokemonPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://pokeapi.co/ws-pokemon");
        wsdl.setSchema(pokemonSchema);
        return wsdl;
    }

    /**
     * Method pokemonSchema with no parameters.
     *
     * @return XsdSchema
     */
    @Bean
    XsdSchema pokemonSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/pokemon.xsd"));
    }

    /**
     * Method marshaller with no parameters.
     *
     * @return Jaxb2Marshaller
     */
    @Bean
    Jaxb2Marshaller marshaller() {
        var m = new Jaxb2Marshaller();
        // paquete generado
        m.setContextPath("com.ws.pokemon.soap.schema");
        return m;
    }
}
