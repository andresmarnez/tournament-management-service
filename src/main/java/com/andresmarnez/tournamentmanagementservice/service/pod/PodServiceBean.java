package com.andresmarnez.tournamentmanagementservice.service.pod;

import com.andresmarnez.tournamentmanagementservice.exception.service.BadRequestServiceException;
import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.PodEntity;
import com.andresmarnez.tournamentmanagementservice.model.PodPlayerResultEntity;
import com.andresmarnez.tournamentmanagementservice.model.StandingEntity;
import com.andresmarnez.tournamentmanagementservice.repository.PodRepository;
import com.andresmarnez.tournamentmanagementservice.repository.RoundRepository;
import com.andresmarnez.tournamentmanagementservice.repository.StandingRepository;
import com.andresmarnez.tournamentmanagementserviceapi.model.game.GameOutcome;
import com.andresmarnez.tournamentmanagementserviceapi.model.game.ScoringRules;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.PodStatus;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.CreatePodRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.SubmitPodResultRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PodServiceBean implements PodService {

    private final PodRepository podRepository;
    private final RoundRepository roundRepository;
    private final StandingRepository standingRepository;

    @Inject
    public PodServiceBean(PodRepository podRepository,
                          RoundRepository roundRepository,
                          StandingRepository standingRepository) {
        this.podRepository = podRepository;
        this.roundRepository = roundRepository;
        this.standingRepository = standingRepository;
    }

    @Override
    public List<PodEntity> getPodsForRound(UUID tournamentId, UUID roundId) {
        return podRepository.findByRoundId(roundId.toString());
    }

    @Override
    public PodEntity getPodById(UUID tournamentId, UUID roundId, UUID podId) {
        PodEntity pod = podRepository.findById(podId.toString())
                .orElseThrow(() -> new NotFoundServiceException("Pod not found: " + podId));
        if (!pod.roundId.equals(roundId.toString())) {
            throw new NotFoundServiceException("Pod does not belong to round: " + roundId);
        }
        return pod;
    }

    @Override
    @Transactional
    public PodEntity createPod(UUID tournamentId, UUID roundId, CreatePodRequest request) {
        if (!roundRepository.existsById(roundId.toString())) {
            throw new NotFoundServiceException("Round not found: " + roundId);
        }
        PodEntity pod = new PodEntity();
        pod.uuid = UUID.randomUUID().toString();
        pod.roundId = roundId.toString();
        pod.tableNumber = request.getTableNumber();
        pod.status = PodStatus.PENDING.name();
        pod.playerIds = request.getPlayerIds().stream().map(UUID::toString).collect(Collectors.toList());
        return podRepository.save(pod);
    }

    @Override
    @Transactional
    public PodEntity submitResult(UUID tournamentId, UUID roundId, UUID podId, SubmitPodResultRequest request) {
        PodEntity pod = getPodById(tournamentId, roundId, podId);
        if (PodStatus.COMPLETED.name().equals(pod.status)) {
            throw new BadRequestServiceException("Pod result already submitted");
        }

        validateResults(request.getResults());

        pod.results.clear();
        for (Map.Entry<UUID, GameOutcome> entry : request.getResults().entrySet()) {
            PodPlayerResultEntity result = new PodPlayerResultEntity();
            result.uuid = UUID.randomUUID().toString();
            result.podId = pod.uuid;
            result.playerId = entry.getKey().toString();
            result.outcome = entry.getValue().name();
            result.points = ScoringRules.pointsFor(entry.getValue());
            pod.results.add(result);

            updateStanding(tournamentId.toString(), entry.getKey().toString(), entry.getValue());
        }

        pod.status = PodStatus.COMPLETED.name();
        pod.completedAt = Instant.now();
        return podRepository.save(pod);
    }

    private void validateResults(Map<UUID, GameOutcome> results) {
        long wins = results.values().stream().filter(o -> o == GameOutcome.WIN).count();
        long draws = results.values().stream().filter(o -> o == GameOutcome.DRAW).count();
        long losses = results.values().stream().filter(o -> o == GameOutcome.LOSS).count();

        boolean allDraw = draws == ScoringRules.POD_SIZE;
        boolean oneWin = wins == 1 && losses == ScoringRules.POD_SIZE - 1;

        if (!allDraw && !oneWin) {
            throw new BadRequestServiceException(
                    "Invalid pod result: must be either 1 WIN + 3 LOSS or 4 DRAW");
        }
    }

    private void updateStanding(String tournamentId, String playerId, GameOutcome outcome) {
        StandingEntity standing = standingRepository
                .findByTournamentIdAndPlayerId(tournamentId, playerId)
                .orElseGet(() -> {
                    StandingEntity s = new StandingEntity();
                    s.uuid = UUID.randomUUID().toString();
                    s.tournamentId = tournamentId;
                    s.playerId = playerId;
                    return s;
                });

        standing.gamesPlayed++;
        standing.totalPoints += ScoringRules.pointsFor(outcome);
        switch (outcome) {
            case WIN  -> standing.wins++;
            case DRAW -> standing.draws++;
            case LOSS -> standing.losses++;
        }
        standingRepository.save(standing);

        recomputeRanks(tournamentId);
    }

    private void recomputeRanks(String tournamentId) {
        List<StandingEntity> standings = standingRepository
                .findByTournamentIdOrderByRankAsc(tournamentId);
        standings.sort((a, b) -> Integer.compare(b.totalPoints, a.totalPoints));
        for (int i = 0; i < standings.size(); i++) {
            standings.get(i).rank = i + 1;
        }
        standingRepository.saveAll(standings);
    }
}
