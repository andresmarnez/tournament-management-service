package com.andresmarnez.tournamentmanagementservice.mappers;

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
    com.andresmarnez.tournamentmanagementservice.service.model.Card cardRequestApiToCard(CreateCardRequest card);

    @Mapping(target = "cardId", source = "uuid")
    Card cardModelToApi(com.andresmarnez.tournamentmanagementservice.service.model.Card card);

    List<Card> cardModelToApi(List<com.andresmarnez.tournamentmanagementservice.service.model.Card> card);

    default CardId mapModelToApi(String uuid){
        return new CardId(UUID.fromString(uuid));
    }

    default String mapSupertype(Set<Supertype> value) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(value);
    }

    default String mapType(Set<Type> value) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(value);
    }

    default String map(Set<Subtype> value) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(value);
    }

    default String mapColorIdentityApiToColorIdentityModel(Set<Color> colorIdentity) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(colorIdentity);
    }

    default String mapManaCost(Map<Color,Integer> manaCost) throws JsonProcessingException {
        return new ObjectMapper().writeValueAsString(manaCost);
    }

    default Set<Color> mapColorIdentityModelToColorIdentityApi(String colorIdentity) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(colorIdentity, new TypeReference<>() {
        });
    }

    default Map<Color,Integer> mapManaCost(String value) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(value, new TypeReference<>() {
        });
    }

    default Set<Supertype> mapSupertypesToApi(String supertypes) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(supertypes, new TypeReference<>() {
        });
    }

    default Set<Type> mapTypesToApi(String value) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(value, new TypeReference<>() {
        });
    }

    default Set<Subtype> mapSubtypesToApi(String value) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(value, new TypeReference<>() {
        });
    }

    default Money map(Double price){
        return new Money(price, "EUR");
    }

}
