package com.andresmarnez.tournamentmanagementservice.service;

import com.andresmarnez.tournamentmanagementservice.service.model.Card;
import com.andresmarnez.tournamentmanagementservice.service.model.CardFilter;

import java.util.List;
import java.util.UUID;

public interface CardService {

    List<Card> getAllCards();
    Card getCardById(UUID uuid);
    List<Card> getCardsFiltered(CardFilter cardFilter);
    String saveCard(Card card);
}
