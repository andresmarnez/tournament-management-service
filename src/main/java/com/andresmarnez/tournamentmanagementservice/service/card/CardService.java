package com.andresmarnez.tournamentmanagementservice.service.card;

import com.andresmarnez.tournamentmanagementservice.model.CardEntity;

import java.util.List;
import java.util.UUID;

public interface CardService {

    List<CardEntity> getAllCards();

    CardEntity getCardById(UUID id);

    String saveCard(CardEntity card);
}
