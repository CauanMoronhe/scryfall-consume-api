package com.github.scryfall_mtg_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.scryfall_mtg_api.model.Card;

public interface CardRepository extends JpaRepository<Card, Long> {
    Optional<Card> findByCardNameIgnoreCase(String cardName);
}