package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.TournamentEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.Tournament;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface TournamentMapper {

    @Mapping(target = "tournamentId.uuid", source = "uuid")
    @Mapping(target = "organizerId.uuid", source = "organizerId")
    @Mapping(target = "format", expression = "java(com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentFormat.valueOf(entity.format))")
    @Mapping(target = "status", expression = "java(com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentStatus.valueOf(entity.status))")
    @Mapping(target = "registeredPlayers", expression = "java(mapPlayerIds(entity.registeredPlayerIds))")
    Tournament entityToApi(TournamentEntity entity);

    List<Tournament> entityToApi(List<TournamentEntity> entities);

    default TournamentId mapTournamentId(String uuid) {
        return new TournamentId(UUID.fromString(uuid));
    }

    default List<UserId> mapPlayerIds(List<String> ids) {
        if (ids == null) return List.of();
        return ids.stream()
                .map(id -> new UserId(UUID.fromString(id)))
                .collect(Collectors.toList());
    }
}
