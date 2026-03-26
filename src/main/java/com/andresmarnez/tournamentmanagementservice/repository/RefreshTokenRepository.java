package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.model.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, String> {

    Optional<RefreshTokenEntity> findByToken(String token);
    void deleteByUserId(String userId);
}
