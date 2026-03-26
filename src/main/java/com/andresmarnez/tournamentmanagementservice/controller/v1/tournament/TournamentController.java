package com.andresmarnez.tournamentmanagementservice.controller.v1.tournament;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.TournamentMapper;
import com.andresmarnez.tournamentmanagementservice.service.tournament.TournamentService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.TournamentResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.exception.TournamentResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.Tournament;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.CreateTournamentRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.UpdateTournamentRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.SecurityContext;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/tournaments")
public class TournamentController implements TournamentResource {

    private final TournamentService tournamentService;
    private final TournamentMapper tournamentMapper;

    @Context
    private SecurityContext securityContext;

    @Inject
    public TournamentController(TournamentService tournamentService, TournamentMapper tournamentMapper) {
        this.tournamentService = tournamentService;
        this.tournamentMapper = tournamentMapper;
    }

    @Override
    public List<Tournament> getAllTournaments() throws TournamentResourceException {
        try {
            return tournamentMapper.entityToApi(tournamentService.getAllTournaments());
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Tournament getTournamentById(UUID id) throws TournamentResourceException {
        try {
            return tournamentMapper.entityToApi(tournamentService.getTournamentById(id));
        } catch (NotFoundServiceException e) {
            throw new TournamentResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public TournamentId createTournament(CreateTournamentRequest request) throws TournamentResourceException {
        try {
            UUID organizerId = UUID.fromString(securityContext.getUserPrincipal().getName());
            return tournamentMapper.mapTournamentId(
                    tournamentService.createTournament(request, organizerId).uuid);
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Tournament updateTournament(UUID id, UpdateTournamentRequest request) throws TournamentResourceException {
        try {
            return tournamentMapper.entityToApi(tournamentService.updateTournament(id, request));
        } catch (NotFoundServiceException e) {
            throw new TournamentResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Tournament registerPlayer(UUID tournamentId) throws TournamentResourceException {
        try {
            UUID playerId = UUID.fromString(securityContext.getUserPrincipal().getName());
            return tournamentMapper.entityToApi(tournamentService.registerPlayer(tournamentId, playerId));
        } catch (NotFoundServiceException e) {
            throw new TournamentResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Tournament unregisterPlayer(UUID tournamentId) throws TournamentResourceException {
        try {
            UUID playerId = UUID.fromString(securityContext.getUserPrincipal().getName());
            return tournamentMapper.entityToApi(tournamentService.unregisterPlayer(tournamentId, playerId));
        } catch (NotFoundServiceException e) {
            throw new TournamentResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public void deleteTournament(UUID id) throws TournamentResourceException {
        try {
            tournamentService.deleteTournament(id);
        } catch (NotFoundServiceException e) {
            throw new TournamentResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new TournamentResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
