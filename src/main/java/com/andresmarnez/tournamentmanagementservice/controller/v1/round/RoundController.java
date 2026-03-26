package com.andresmarnez.tournamentmanagementservice.controller.v1.round;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.RoundMapper;
import com.andresmarnez.tournamentmanagementservice.service.round.RoundService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.RoundResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.exception.RoundResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.Round;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.round.CreateRoundRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/tournaments/{tournamentId}/rounds")
public class RoundController implements RoundResource {

    private final RoundService roundService;
    private final RoundMapper roundMapper;

    @Inject
    public RoundController(RoundService roundService, RoundMapper roundMapper) {
        this.roundService = roundService;
        this.roundMapper = roundMapper;
    }

    @Override
    public List<Round> getRounds(UUID tournamentId) throws RoundResourceException {
        try {
            return roundMapper.entityToApi(roundService.getRounds(tournamentId));
        } catch (Exception e) {
            throw new RoundResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Round getRoundById(UUID tournamentId, UUID roundId) throws RoundResourceException {
        try {
            return roundMapper.entityToApi(roundService.getRoundById(tournamentId, roundId));
        } catch (NotFoundServiceException e) {
            throw new RoundResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new RoundResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public RoundId createRound(UUID tournamentId, CreateRoundRequest request) throws RoundResourceException {
        try {
            return roundMapper.mapRoundId(roundService.createRound(tournamentId, request).uuid);
        } catch (NotFoundServiceException e) {
            throw new RoundResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new RoundResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Round startRound(UUID tournamentId, UUID roundId) throws RoundResourceException {
        try {
            return roundMapper.entityToApi(roundService.startRound(tournamentId, roundId));
        } catch (NotFoundServiceException e) {
            throw new RoundResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new RoundResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Round completeRound(UUID tournamentId, UUID roundId) throws RoundResourceException {
        try {
            return roundMapper.entityToApi(roundService.completeRound(tournamentId, roundId));
        } catch (NotFoundServiceException e) {
            throw new RoundResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new RoundResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
