package com.ultimamilla.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;

import java.util.ArrayList;

/**
 * Configuración de MongoDB.
 * Aquí se pueden registrar conversiones personalizadas si fuera necesario.
 */
@Configuration
public class MongoConfig {

    @Bean
    public MongoCustomConversions customConversions() {
        return new MongoCustomConversions(new ArrayList<>());
    }
}
