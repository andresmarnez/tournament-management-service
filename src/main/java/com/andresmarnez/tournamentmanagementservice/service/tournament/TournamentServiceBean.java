package com.andresmarnez.tournamentmanagementservice.service.tournament;

import com.andresmarnez.tournamentmanagementservice.exception.service.BadRequestServiceException;
import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.TournamentEntity;
import com.andresmarnez.tournamentmanagementservice.repository.TournamentRepository;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentStatus;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.CreateTournamentRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.UpdateTournamentRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class TournamentServiceBean implements TournamentService {

    private final TournamentRepository tournamentRepository;

    @Inject
    public TournamentServiceBean(TournamentRepository tournamentRepository) {
        this.tournamentRepository = tournamentRepository;
    }

    @Override
    public List<TournamentEntity> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    @Override
    public TournamentEntity getTournamentById(UUID id) {
        return tournamentRepository.findById(id.toString())
                .orElseThrow(() -> new NotFoundServiceException("Tournament not found: " + id));
    }

    @Override
    @Transactional
    public TournamentEntity createTournament(CreateTournamentRequest request, UUID organizerId) {
        TournamentEntity tournament = new TournamentEntity();
        tournament.uuid = UUID.randomUUID().toString();
        tournament.name = request.getName();
        tournament.description = request.getDescription();
        tournament.format = request.getFormat().name();
        tournament.status = TournamentStatus.DRAFT.name();
        tournament.organizerId = organizerId.toString();
        tournament.maxPlayers = request.getMaxPlayers();
        tournament.totalRounds = request.getTotalRounds();
        tournament.createdAt = Instant.now();
        return tournamentRepository.save(tournament);
    }

    @Override
    @Transactional
    public TournamentEntity updateTournament(UUID id, UpdateTournamentRequest request) {
        TournamentEntity tournament = getTournamentById(id);
        if (request.getName() != null) tournament.name = request.getName();
        if (request.getDescription() != null) tournament.description = request.getDescription();
        if (request.getStatus() != null) tournament.status = request.getStatus().name();
        if (request.getMaxPlayers() != null) tournament.maxPlayers = request.getMaxPlayers();
        if (request.getTotalRounds() != null) tournament.totalRounds = request.getTotalRounds();
        return tournamentRepository.save(tournament);
    }

    @Override
    @Transactional
    public TournamentEntity registerPlayer(UUID tournamentId, UUID playerId) {
        TournamentEntity tournament = getTournamentById(tournamentId);
        if (!TournamentStatus.REGISTRATION.name().equals(tournament.status)) {
            throw new BadRequestServiceException("Tournament is not open for registration");
        }
        if (tournament.registeredPlayerIds.contains(playerId.toString())) {
            throw new BadRequestServiceException("Player already registered");
        }
        if (tournament.registeredPlayerIds.size() >= tournament.maxPlayers) {
            throw new BadRequestServiceException("Tournament is full");
        }
        tournament.registeredPlayerIds.add(playerId.toString());
        return tournamentRepository.save(tournament);
    }

    @Override
    @Transactional
    public TournamentEntity unregisterPlayer(UUID tournamentId, UUID playerId) {
        TournamentEntity tournament = getTournamentById(tournamentId);
        if (!tournament.registeredPlayerIds.remove(playerId.toString())) {
            throw new BadRequestServiceException("Player is not registered in this tournament");
        }
        return tournamentRepository.save(tournament);
    }

    @Override
    @Transactional
    public void deleteTournament(UUID id) {
        TournamentEntity tournament = getTournamentById(id);
        tournamentRepository.delete(tournament);
    }
}
