package com.ws.pokemon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Class WsPokemonApplication.
 */
@SpringBootApplication
@EnableFeignClients
public class WsPokemonApplication {

    /**
     * Method main with parameters: String[] args.
     *
     * @param args String[]
     */
    public static void main(String[] args) {
        SpringApplication.run(WsPokemonApplication.class, args);
    }
}
