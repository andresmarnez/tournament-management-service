package com.andresmarnez.tournamentmanagementservice.mappers;

import com.andresmarnez.tournamentmanagementservice.model.CardEntity;
import com.andresmarnez.tournamentmanagementserviceapi.model.Card;
import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.model.Money;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Color;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Subtype;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Supertype;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Type;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CreateCardRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.*;

@Mapper(componentModel = "spring")
public interface CardMapper {

    @Mapping(target = "currency", source = "card.price.currency")
    @Mapping(target = "price", source = "card.price.amount")
    CardEntity requestToEntity(CreateCardRequest card);

    @Mapping(target = "cardId.uuid", source = "uuid")
    @Mapping(target = "price", expression = "java(mapMoney(entity.price, entity.currency))")
    @Mapping(target = "colorIdentity", expression = "java(mapColorIdentity(entity.colorIdentity))")
    @Mapping(target = "manaCost", expression = "java(mapManaCostToApi(entity.manaCost))")
    @Mapping(target = "supertypes", expression = "java(mapSupertypes(entity.supertypes))")
    @Mapping(target = "types", expression = "java(mapTypes(entity.types))")
    @Mapping(target = "subtypes", expression = "java(mapSubtypes(entity.subtypes))")
    Card entityToApi(CardEntity entity);

    List<Card> entityToApi(List<CardEntity> entities);

    default CardId mapCardId(String uuid) {
        return new CardId(UUID.fromString(uuid));
    }

    default String mapColorIdentityToEntity(Set<Color> colorIdentity) {
        try {
            return new ObjectMapper().writeValueAsString(colorIdentity);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize colorIdentity", e);
        }
    }

    default String mapManaCostToEntity(Map<Color, Integer> manaCost) {
        try {
            return new ObjectMapper().writeValueAsString(manaCost);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize manaCost", e);
        }
    }

    default String mapSupertypesToEntity(Set<Supertype> value) {
        try {
            return new ObjectMapper().writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize supertypes", e);
        }
    }

    default String mapTypesToEntity(Set<Type> value) {
        try {
            return new ObjectMapper().writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize types", e);
        }
    }

    default String mapSubtypesToEntity(Set<Subtype> value) {
        try {
            return new ObjectMapper().writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize subtypes", e);
        }
    }

    default Set<Color> mapColorIdentity(String value) {
        if (value == null) return Set.of();
        try {
            return new ObjectMapper().readValue(value, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize colorIdentity", e);
        }
    }

    default Map<Color, Integer> mapManaCostToApi(String value) {
        if (value == null) return Map.of();
        try {
            return new ObjectMapper().readValue(value, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize manaCost", e);
        }
    }

    default Set<Supertype> mapSupertypes(String value) {
        if (value == null) return Set.of();
        try {
            return new ObjectMapper().readValue(value, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize supertypes", e);
        }
    }

    default Set<Type> mapTypes(String value) {
        if (value == null) return Set.of();
        try {
            return new ObjectMapper().readValue(value, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize types", e);
        }
    }

    default Set<Subtype> mapSubtypes(String value) {
        if (value == null) return Set.of();
        try {
            return new ObjectMapper().readValue(value, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize subtypes", e);
        }
    }

    default Money mapMoney(Double amount, String currency) {
        if (amount == null) return null;
        return new Money(amount, currency != null ? currency : "EUR");
    }
}
