package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.service.model.Card;
import com.andresmarnez.tournamentmanagementservice.service.model.CardFilter;

import java.util.List;

public interface CardRepositoryCustom {

    List<Card> findAll();
    List<Card> findAllByCardFilter(CardFilter cardFilter);
    String createCard(Card card);
    void updateCard(Card card);
}
