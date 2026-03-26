package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.model.StandingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StandingRepository extends JpaRepository<StandingEntity, String> {

    List<StandingEntity> findByTournamentIdOrderByRankAsc(String tournamentId);
    Optional<StandingEntity> findByTournamentIdAndPlayerId(String tournamentId, String playerId);
}
