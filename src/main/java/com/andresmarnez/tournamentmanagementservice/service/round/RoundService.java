package com.andresmarnez.tournamentmanagementservice.service.round;

import com.andresmarnez.tournamentmanagementservice.model.RoundEntity;
import com.andresmarnez.tournamentmanagementserviceapi.requests.round.CreateRoundRequest;

import java.util.List;
import java.util.UUID;

public interface RoundService {

    List<RoundEntity> getRounds(UUID tournamentId);

    RoundEntity getRoundById(UUID tournamentId, UUID roundId);

    RoundEntity createRound(UUID tournamentId, CreateRoundRequest request);

    RoundEntity startRound(UUID tournamentId, UUID roundId);

    RoundEntity completeRound(UUID tournamentId, UUID roundId);
}
