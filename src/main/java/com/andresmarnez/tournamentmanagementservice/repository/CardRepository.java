package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.model.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends JpaRepository<CardEntity, String> {
}
