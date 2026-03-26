package com.andresmarnez.tournamentmanagementservice.repository;

import com.andresmarnez.tournamentmanagementservice.service.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends JpaRepository<Card, String>, CardRepositoryCustom {

}
