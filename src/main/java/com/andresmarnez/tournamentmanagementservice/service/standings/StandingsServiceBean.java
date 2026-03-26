package com.andresmarnez.tournamentmanagementservice.service.standings;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.StandingEntity;
import com.andresmarnez.tournamentmanagementservice.repository.StandingRepository;
import jakarta.inject.Inject;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class StandingsServiceBean implements StandingsService {

    private final StandingRepository standingRepository;

    @Inject
    public StandingsServiceBean(StandingRepository standingRepository) {
        this.standingRepository = standingRepository;
    }

    @Override
    public List<StandingEntity> getStandings(UUID tournamentId) {
        return standingRepository.findByTournamentIdOrderByRankAsc(tournamentId.toString());
    }

    @Override
    public StandingEntity getPlayerStanding(UUID tournamentId, UUID playerId) {
        return standingRepository
                .findByTournamentIdAndPlayerId(tournamentId.toString(), playerId.toString())
                .orElseThrow(() -> new NotFoundServiceException(
                        "Standing not found for player " + playerId + " in tournament " + tournamentId));
    }
}
