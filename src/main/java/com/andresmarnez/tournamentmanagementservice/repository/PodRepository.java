package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.model.PodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PodRepository extends JpaRepository<PodEntity, String> {

    List<PodEntity> findByRoundId(String roundId);
}
