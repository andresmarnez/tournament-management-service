package com.andresmarnez.tournamentmanagementservice.service.deck;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.DeckEntity;
import com.andresmarnez.tournamentmanagementservice.repository.DeckRepository;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.CreateDeckRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.UpdateDeckRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class DeckServiceBean implements DeckService {

    private final DeckRepository deckRepository;

    @Inject
    public DeckServiceBean(DeckRepository deckRepository) {
        this.deckRepository = deckRepository;
    }

    @Override
    public List<DeckEntity> getMyDecks(UUID ownerId) {
        return deckRepository.findByOwnerId(ownerId.toString());
    }

    @Override
    public DeckEntity getDeckById(UUID id) {
        return deckRepository.findById(id.toString())
                .orElseThrow(() -> new NotFoundServiceException("Deck not found: " + id));
    }

    @Override
    @Transactional
    public DeckEntity createDeck(UUID ownerId, CreateDeckRequest request) {
        DeckEntity deck = new DeckEntity();
        deck.uuid = UUID.randomUUID().toString();
        deck.ownerId = ownerId.toString();
        deck.name = request.getName();
        deck.commanderIds = request.getCommanderIds().stream().map(UUID::toString).collect(Collectors.toList());
        deck.cardIds = request.getCardIds().stream().map(UUID::toString).collect(Collectors.toList());
        return deckRepository.save(deck);
    }

    @Override
    @Transactional
    public DeckEntity updateDeck(UUID id, UpdateDeckRequest request) {
        DeckEntity deck = getDeckById(id);
        if (request.getName() != null) deck.name = request.getName();
        if (request.getCommanderIds() != null) {
            deck.commanderIds = request.getCommanderIds().stream().map(UUID::toString).collect(Collectors.toList());
        }
        if (request.getCardIds() != null) {
            deck.cardIds = request.getCardIds().stream().map(UUID::toString).collect(Collectors.toList());
        }
        return deckRepository.save(deck);
    }

    @Override
    @Transactional
    public void deleteDeck(UUID id) {
        DeckEntity deck = getDeckById(id);
        deckRepository.delete(deck);
    }
}
