package com.andresmarnez.tournamentmanagementservice.service.tournament;

import com.andresmarnez.tournamentmanagementservice.model.TournamentEntity;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.CreateTournamentRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.UpdateTournamentRequest;

import java.util.List;
import java.util.UUID;

public interface TournamentService {

    List<TournamentEntity> getAllTournaments();

    TournamentEntity getTournamentById(UUID id);

    TournamentEntity createTournament(CreateTournamentRequest request, UUID organizerId);

    TournamentEntity updateTournament(UUID id, UpdateTournamentRequest request);

    TournamentEntity registerPlayer(UUID tournamentId, UUID playerId);

    TournamentEntity unregisterPlayer(UUID tournamentId, UUID playerId);

    void deleteTournament(UUID id);
}
