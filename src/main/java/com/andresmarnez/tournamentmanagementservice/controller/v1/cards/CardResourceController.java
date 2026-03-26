package com.andresmarnez.tournamentmanagementservice.controller.v1.cards;

import com.andresmarnez.tournamentmanagementservice.mappers.CardMapper;
import com.andresmarnez.tournamentmanagementservice.service.CardService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.CardResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.CardResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.Card;
import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CardFilters;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CreateCardRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/cards")
public class CardResourceController implements CardResource {

    private CardService cardService;
    private CardMapper cardMapper;

    @Inject
    public CardResourceController(CardService cardService, CardMapper cardMapper) {
        this.cardService = cardService;
        this.cardMapper = cardMapper;
    }

    @Override
    public List<Card> getAllCards() {
        return cardMapper.cardModelToApi(cardService.getAllCards());
    }

    @Override
    public Card getCardsById(UUID id) {
        return cardMapper.cardModelToApi(cardService.getCardById(id));
    }

    @Override
    public CardId saveCard(CreateCardRequest createCardRequest) throws CardResourceException {
        String uuid = cardService.saveCard(cardMapper.cardRequestApiToCard(createCardRequest));
        return cardMapper.mapModelToApi(uuid);
    }

}
