package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cards")
public class CardEntity {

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
