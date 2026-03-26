package com.andresmarnez.tournamentmanagementservice.service.deck;

import com.andresmarnez.tournamentmanagementservice.model.DeckEntity;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.CreateDeckRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.UpdateDeckRequest;

import java.util.List;
import java.util.UUID;

public interface DeckService {

    List<DeckEntity> getMyDecks(UUID ownerId);

    DeckEntity getDeckById(UUID id);

    DeckEntity createDeck(UUID ownerId, CreateDeckRequest request);

    DeckEntity updateDeck(UUID id, UpdateDeckRequest request);

    void deleteDeck(UUID id);
}
