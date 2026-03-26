package com.andresmarnez.tournamentmanagementservice.config;

import com.andresmarnez.tournamentmanagementservice.controller.v1.cards.CardResourceController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.engineering.EngineeringController;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();
        config.register(CardResourceController.class);
        config.register(EngineeringController.class);
        return config;
    }
}