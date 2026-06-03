package com.ultimamilla.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuración general de la aplicación.
 * Registra beans de infraestructura como RestTemplate para Google Maps API.
 */
@Configuration
public class AppConfig {

    /**
     * RestTemplate para llamadas HTTP salientes (Google Maps API).
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
