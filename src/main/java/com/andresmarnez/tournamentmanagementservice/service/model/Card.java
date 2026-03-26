package com.andresmarnez.tournamentmanagementservice.service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cards")
public class Card {

    @Id
    public String uuid;
    public String name;
    public String supertypes;
    public String types;
    public String subtypes;
    public String colorIdentity;
    public String manaCost;
    public Double price;
    public String currency;
    public String text;
    public String imageUrl;
}
