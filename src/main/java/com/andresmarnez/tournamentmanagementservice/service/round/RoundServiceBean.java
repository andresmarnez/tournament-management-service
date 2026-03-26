package com.andresmarnez.tournamentmanagementservice.service.round;

import com.andresmarnez.tournamentmanagementservice.exception.service.BadRequestServiceException;
import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.RoundEntity;
import com.andresmarnez.tournamentmanagementservice.repository.RoundRepository;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundStatus;
import com.andresmarnez.tournamentmanagementserviceapi.requests.round.CreateRoundRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class RoundServiceBean implements RoundService {

    private final RoundRepository roundRepository;

    @Inject
    public RoundServiceBean(RoundRepository roundRepository) {
        this.roundRepository = roundRepository;
    }

    @Override
    public List<RoundEntity> getRounds(UUID tournamentId) {
        return roundRepository.findByTournamentId(tournamentId.toString());
    }

    @Override
    public RoundEntity getRoundById(UUID tournamentId, UUID roundId) {
        RoundEntity round = roundRepository.findById(roundId.toString())
                .orElseThrow(() -> new NotFoundServiceException("Round not found: " + roundId));
        if (!round.tournamentId.equals(tournamentId.toString())) {
            throw new NotFoundServiceException("Round does not belong to tournament: " + tournamentId);
        }
        return round;
    }

    @Override
    @Transactional
    public RoundEntity createRound(UUID tournamentId, CreateRoundRequest request) {
        RoundEntity round = new RoundEntity();
        round.uuid = UUID.randomUUID().toString();
        round.tournamentId = tournamentId.toString();
        round.roundNumber = request.getRoundNumber();
        round.status = RoundStatus.PENDING.name();
        return roundRepository.save(round);
    }

    @Override
    @Transactional
    public RoundEntity startRound(UUID tournamentId, UUID roundId) {
        RoundEntity round = getRoundById(tournamentId, roundId);
        if (!RoundStatus.PENDING.name().equals(round.status)) {
            throw new BadRequestServiceException("Round cannot be started from status: " + round.status);
        }
        round.status = RoundStatus.ACTIVE.name();
        round.startedAt = Instant.now();
        return roundRepository.save(round);
    }

    @Override
    @Transactional
    public RoundEntity completeRound(UUID tournamentId, UUID roundId) {
        RoundEntity round = getRoundById(tournamentId, roundId);
        if (!RoundStatus.ACTIVE.name().equals(round.status)) {
            throw new BadRequestServiceException("Round cannot be completed from status: " + round.status);
        }
        round.status = RoundStatus.COMPLETED.name();
        round.completedAt = Instant.now();
        return roundRepository.save(round);
    }
}
