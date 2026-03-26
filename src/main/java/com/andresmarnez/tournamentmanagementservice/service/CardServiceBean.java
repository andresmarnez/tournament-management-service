package com.andresmarnez.tournamentmanagementservice.service;

import com.andresmarnez.tournamentmanagementservice.repository.CardRepository;
import com.andresmarnez.tournamentmanagementservice.service.model.Card;
import com.andresmarnez.tournamentmanagementservice.service.model.CardFilter;
import jakarta.inject.Inject;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class CardServiceBean implements CardService{

    @Inject
    private CardRepository cardRepository;

    @Override
    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    @Override
    public Card getCardById(UUID uuid) {
        Optional<Card> optionalCard = cardRepository.findById(uuid.toString());
        return optionalCard.get();
    }

    @Override
    public List<Card> getCardsFiltered(CardFilter cardFilter) {
        return cardRepository.findAllByCardFilter(cardFilter);
    }

    @Override
    public String saveCard(Card card) {
        UUID uuid = UUID.randomUUID();
        card.uuid = uuid.toString();
        return cardRepository.createCard(card);
    }
}
