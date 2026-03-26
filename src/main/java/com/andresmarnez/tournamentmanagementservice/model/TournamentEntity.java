package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tournaments")
public class TournamentEntity {

    @Id
    public String uuid;

    @Column(nullable = false)
    public String name;

    public String description;

    @Column(nullable = false)
    public String format;

    @Column(nullable = false)
    public String status;

    @Column(nullable = false)
    public String organizerId;

    @ElementCollection
    @CollectionTable(name = "tournament_registered_players", joinColumns = @JoinColumn(name = "tournament_id"))
    @Column(name = "player_id")
    public List<String> registeredPlayerIds = new ArrayList<>();

    public int maxPlayers;

    public int totalRounds;

    @Column(nullable = false)
    public Instant createdAt;

    public Instant startedAt;

    public Instant completedAt;
}
