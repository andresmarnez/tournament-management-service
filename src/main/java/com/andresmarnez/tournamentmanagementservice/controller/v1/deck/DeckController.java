package com.andresmarnez.tournamentmanagementservice.controller.v1.deck;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.DeckMapper;
import com.andresmarnez.tournamentmanagementservice.service.deck.DeckService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.DeckResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.DeckResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.model.deck.Deck;
import com.andresmarnez.tournamentmanagementserviceapi.model.deck.DeckId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.CreateDeckRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.UpdateDeckRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.SecurityContext;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/decks")
public class DeckController implements DeckResource {

    private final DeckService deckService;
    private final DeckMapper deckMapper;

    @Context
    private SecurityContext securityContext;

    @Inject
    public DeckController(DeckService deckService, DeckMapper deckMapper) {
        this.deckService = deckService;
        this.deckMapper = deckMapper;
    }

    @Override
    public List<Deck> getMyDecks() throws DeckResourceException {
        try {
            UUID ownerId = UUID.fromString(securityContext.getUserPrincipal().getName());
            return deckMapper.entityToApi(deckService.getMyDecks(ownerId));
        } catch (Exception e) {
            throw new DeckResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Deck getDeckById(UUID id) throws DeckResourceException {
        try {
            return deckMapper.entityToApi(deckService.getDeckById(id));
        } catch (NotFoundServiceException e) {
            throw new DeckResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new DeckResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public DeckId createDeck(CreateDeckRequest request) throws DeckResourceException {
        try {
            UUID ownerId = UUID.fromString(securityContext.getUserPrincipal().getName());
            return deckMapper.mapDeckId(deckService.createDeck(ownerId, request).uuid);
        } catch (Exception e) {
            throw new DeckResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Deck updateDeck(UUID id, UpdateDeckRequest request) throws DeckResourceException {
        try {
            return deckMapper.entityToApi(deckService.updateDeck(id, request));
        } catch (NotFoundServiceException e) {
            throw new DeckResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new DeckResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public void deleteDeck(UUID id) throws DeckResourceException {
        try {
            deckService.deleteDeck(id);
        } catch (NotFoundServiceException e) {
            throw new DeckResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new DeckResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
