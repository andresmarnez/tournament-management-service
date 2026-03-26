package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.DeckEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import com.andresmarnez.tournamentmanagementserviceapi.model.deck.Deck;
import com.andresmarnez.tournamentmanagementserviceapi.model.deck.DeckId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface DeckMapper {

    @Mapping(target = "deckId.uuid", source = "uuid")
    @Mapping(target = "ownerId.uuid", source = "ownerId")
    @Mapping(target = "commanderIds", expression = "java(mapCardIds(entity.commanderIds))")
    @Mapping(target = "cardIds", expression = "java(mapCardIds(entity.cardIds))")
    Deck entityToApi(DeckEntity entity);

    List<Deck> entityToApi(List<DeckEntity> entities);

    default DeckId mapDeckId(String uuid) {
        return new DeckId(UUID.fromString(uuid));
    }

    default List<CardId> mapCardIds(List<String> ids) {
        if (ids == null) return List.of();
        return ids.stream().map(id -> new CardId(UUID.fromString(id))).collect(Collectors.toList());
    }
}
