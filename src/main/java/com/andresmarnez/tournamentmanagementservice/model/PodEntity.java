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
@Table(name = "pods")
public class PodEntity {

    @Id
    public String uuid;

    @Column(nullable = false)
    public String roundId;

    public int tableNumber;

    @Column(nullable = false)
    public String status;

    @ElementCollection
    @CollectionTable(name = "pod_players", joinColumns = @JoinColumn(name = "pod_id"))
    @Column(name = "player_id")
    public List<String> playerIds = new ArrayList<>();

    @OneToMany(mappedBy = "podId", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<PodPlayerResultEntity> results = new ArrayList<>();

    public Instant completedAt;
}
