package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "decks")
public class DeckEntity {

    @Id
    public String uuid;

    @Column(nullable = false)
    public String ownerId;

    @Column(nullable = false)
    public String name;

    @ElementCollection
    @CollectionTable(name = "deck_commanders", joinColumns = @JoinColumn(name = "deck_id"))
    @Column(name = "card_id")
    public List<String> commanderIds = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "deck_cards", joinColumns = @JoinColumn(name = "deck_id"))
    @Column(name = "card_id")
    public List<String> cardIds = new ArrayList<>();
}
