package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "pod_player_results")
public class PodPlayerResultEntity {

    @Id
    public String uuid;

    @Column(nullable = false)
    public String podId;

    @Column(nullable = false)
    public String playerId;

    @Column(nullable = false)
    public String outcome;

    public int points;
}
