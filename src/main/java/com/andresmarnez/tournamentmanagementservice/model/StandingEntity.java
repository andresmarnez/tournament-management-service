package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "standings")
public class StandingEntity {

    @Id
    public String uuid;

    @Column(nullable = false)
    public String playerId;

    @Column(nullable = false)
    public String tournamentId;

    public int rank;
    public int totalPoints;
    public int wins;
    public int draws;
    public int losses;
    public int gamesPlayed;
}
