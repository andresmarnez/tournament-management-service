package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.RoundEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.Round;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundId;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface RoundMapper {

    @Mapping(target = "roundId.uuid", source = "uuid")
    @Mapping(target = "tournamentId.uuid", source = "tournamentId")
    @Mapping(target = "status", expression = "java(com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundStatus.valueOf(entity.status))")
    Round entityToApi(RoundEntity entity);

    List<Round> entityToApi(List<RoundEntity> entities);

    default RoundId mapRoundId(String uuid) {
        return new RoundId(UUID.fromString(uuid));
    }

    default TournamentId mapTournamentId(String uuid) {
        return new TournamentId(UUID.fromString(uuid));
    }
}
