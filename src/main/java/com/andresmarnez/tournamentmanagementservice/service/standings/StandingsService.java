package com.andresmarnez.tournamentmanagementservice.service.standings;

import com.andresmarnez.tournamentmanagementservice.model.StandingEntity;

import java.util.List;
import java.util.UUID;

public interface StandingsService {

    List<StandingEntity> getStandings(UUID tournamentId);

    StandingEntity getPlayerStanding(UUID tournamentId, UUID playerId);
}
