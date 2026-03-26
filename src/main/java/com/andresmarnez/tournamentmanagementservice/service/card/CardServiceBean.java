package com.andresmarnez.tournamentmanagementservice.service.card;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.model.CardEntity;
import com.andresmarnez.tournamentmanagementservice.repository.CardRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class CardServiceBean implements CardService {

    private final CardRepository cardRepository;

    @Inject
    public CardServiceBean(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @Override
    public List<CardEntity> getAllCards() {
        return cardRepository.findAll();
    }

    @Override
    public CardEntity getCardById(UUID id) {
        return cardRepository.findById(id.toString())
                .orElseThrow(() -> new NotFoundServiceException("Card not found: " + id));
    }

    @Override
    @Transactional
    public String saveCard(CardEntity card) {
        card.uuid = UUID.randomUUID().toString();
        return cardRepository.save(card).uuid;
    }
}
