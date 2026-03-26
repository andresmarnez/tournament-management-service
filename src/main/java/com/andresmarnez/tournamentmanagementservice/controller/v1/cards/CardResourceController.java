package com.andresmarnez.tournamentmanagementservice.controller.v1.cards;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.CardMapper;
import com.andresmarnez.tournamentmanagementservice.service.card.CardService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.CardResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.CardResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.model.Card;
import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CreateCardRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/cards")
public class CardResourceController implements CardResource {

    private final CardService cardService;
    private final CardMapper cardMapper;

    @Inject
    public CardResourceController(CardService cardService, CardMapper cardMapper) {
        this.cardService = cardService;
        this.cardMapper = cardMapper;
    }

    @Override
    public List<Card> getAllCards() throws CardResourceException {
        try {
            return cardMapper.entityToApi(cardService.getAllCards());
        } catch (Exception e) {
            throw new CardResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Card getCardsById(UUID id) throws CardResourceException {
        try {
            return cardMapper.entityToApi(cardService.getCardById(id));
        } catch (NotFoundServiceException e) {
            throw new CardResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new CardResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public CardId saveCard(CreateCardRequest createCardRequest) throws CardResourceException {
        try {
            return cardMapper.mapCardId(cardService.saveCard(cardMapper.requestToEntity(createCardRequest)));
        } catch (Exception e) {
            throw new CardResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
