package com.andresmarnez.tournamentmanagementservice.config;

import com.andresmarnez.tournamentmanagementservice.controller.v1.auth.AuthController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.cards.CardResourceController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.deck.DeckController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.engineering.EngineeringController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.pod.PodController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.round.RoundController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.standings.StandingsController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.tournament.TournamentController;
import com.andresmarnez.tournamentmanagementservice.controller.v1.user.UserController;
import com.andresmarnez.tournamentmanagementservice.exception.mapper.ResourceExceptionMapper;
import com.andresmarnez.tournamentmanagementservice.security.TournamentAuthenticationFilter;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();

        // Controllers
        config.register(AuthController.class);
        config.register(UserController.class);
        config.register(TournamentController.class);
        config.register(RoundController.class);
        config.register(PodController.class);
        config.register(CardResourceController.class);
        config.register(DeckController.class);
        config.register(StandingsController.class);
        config.register(EngineeringController.class);

        // Filters
        config.register(TournamentAuthenticationFilter.class);

        // Exception mappers
        config.register(ResourceExceptionMapper.class);

        return config;
    }
}