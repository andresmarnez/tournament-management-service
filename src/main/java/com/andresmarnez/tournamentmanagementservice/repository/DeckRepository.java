package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.model.DeckEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeckRepository extends JpaRepository<DeckEntity, String> {

    List<DeckEntity> findByOwnerId(String ownerId);
}
