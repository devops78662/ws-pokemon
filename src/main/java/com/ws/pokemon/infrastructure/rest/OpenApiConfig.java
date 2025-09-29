package com.ws.pokemon.infrastructure.rest;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Class OpenApiConfig.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Method openAPI with no parameters.
     *
     * @return OpenAPI
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info().title("ws-pokemon Observability API").version("1.0"));
    }
}
