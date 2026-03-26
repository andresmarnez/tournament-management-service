package com.andresmarnez.tournamentmanagementservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "refresh_tokens")
public class RefreshTokenEntity {

    @Id
    public String uuid;

    @Column(nullable = false, unique = true)
    public String token;

    @Column(nullable = false)
    public String userId;

    @Column(nullable = false)
    public Instant expiresAt;

    public boolean revoked;
}
