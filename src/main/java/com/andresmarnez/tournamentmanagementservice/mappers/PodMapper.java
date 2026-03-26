package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.PodEntity;
import com.andresmarnez.tournamentmanagementservice.model.PodPlayerResultEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import com.andresmarnez.tournamentmanagementserviceapi.model.game.GameOutcome;
import com.andresmarnez.tournamentmanagementserviceapi.model.game.PlayerResult;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.Pod;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.PodId;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface PodMapper {

    @Mapping(target = "podId.uuid", source = "uuid")
    @Mapping(target = "roundId.uuid", source = "roundId")
    @Mapping(target = "status", expression = "java(com.andresmarnez.tournamentmanagementserviceapi.model.pod.PodStatus.valueOf(entity.status))")
    @Mapping(target = "players", expression = "java(mapPlayerIds(entity.playerIds))")
    @Mapping(target = "results", expression = "java(mapResults(entity.results))")
    Pod entityToApi(PodEntity entity);

    List<Pod> entityToApi(List<PodEntity> entities);

    default PodId mapPodId(String uuid) {
        return new PodId(UUID.fromString(uuid));
    }

    default RoundId mapRoundId(String uuid) {
        return new RoundId(UUID.fromString(uuid));
    }

    default List<UserId> mapPlayerIds(List<String> ids) {
        if (ids == null) return List.of();
        return ids.stream().map(id -> new UserId(UUID.fromString(id))).collect(Collectors.toList());
    }

    default List<PlayerResult> mapResults(List<PodPlayerResultEntity> results) {
        if (results == null) return List.of();
        return results.stream()
                .map(r -> PlayerResult.of(
                        new UserId(UUID.fromString(r.playerId)),
                        GameOutcome.valueOf(r.outcome)))
                .collect(Collectors.toList());
    }
}
