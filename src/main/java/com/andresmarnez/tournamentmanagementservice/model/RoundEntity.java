package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "rounds")
public class RoundEntity {

    @Id
    public String uuid;

    @Column(nullable = false)
    public String tournamentId;

    @Column(nullable = false)
    public int roundNumber;

    @Column(nullable = false)
    public String status;

    public Instant startedAt;

    public Instant completedAt;
}
