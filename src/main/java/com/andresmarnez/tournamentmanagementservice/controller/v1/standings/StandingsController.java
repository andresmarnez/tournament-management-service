package com.andresmarnez.tournamentmanagementservice.controller.v1.standings;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.StandingsMapper;
import com.andresmarnez.tournamentmanagementservice.service.standings.StandingsService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.StandingsResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.exception.StandingsResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.standing.Standing;
import com.andresmarnez.tournamentmanagementserviceapi.model.standing.TournamentStandings;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/tournaments/{tournamentId}/standings")
public class StandingsController implements StandingsResource {

    private final StandingsService standingsService;
    private final StandingsMapper standingsMapper;

    @Inject
    public StandingsController(StandingsService standingsService, StandingsMapper standingsMapper) {
        this.standingsService = standingsService;
        this.standingsMapper = standingsMapper;
    }

    @Override
    public TournamentStandings getStandings(UUID tournamentId) throws StandingsResourceException {
        try {
            List<com.andresmarnez.tournamentmanagementservice.model.StandingEntity> entities =
                    standingsService.getStandings(tournamentId);
            return standingsMapper.toTournamentStandings(tournamentId.toString(), entities, 0, 0);
        } catch (Exception e) {
            throw new StandingsResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Standing getPlayerStanding(UUID tournamentId, UUID playerId) throws StandingsResourceException {
        try {
            return standingsMapper.entityToApi(standingsService.getPlayerStanding(tournamentId, playerId));
        } catch (NotFoundServiceException e) {
            throw new StandingsResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new StandingsResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
