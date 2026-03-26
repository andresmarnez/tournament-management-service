package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.StandingEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import com.andresmarnez.tournamentmanagementserviceapi.model.standing.Standing;
import com.andresmarnez.tournamentmanagementserviceapi.model.standing.TournamentStandings;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface StandingsMapper {

    @Mapping(target = "playerId.uuid", source = "playerId")
    @Mapping(target = "tournamentId.uuid", source = "tournamentId")
    Standing entityToApi(StandingEntity entity);

    default TournamentStandings toTournamentStandings(String tournamentId, List<StandingEntity> entities,
                                                       int currentRound, int totalRounds) {
        List<Standing> standings = entities.stream().map(this::entityToApi).collect(Collectors.toList());
        return TournamentStandings.builder()
                .tournamentId(new TournamentId(UUID.fromString(tournamentId)))
                .standings(standings)
                .currentRound(currentRound)
                .totalRounds(totalRounds)
                .build();
    }

    default UserId mapUserId(String uuid) {
        return new UserId(UUID.fromString(uuid));
    }

    default TournamentId mapTournamentId(String uuid) {
        return new TournamentId(UUID.fromString(uuid));
    }
}
