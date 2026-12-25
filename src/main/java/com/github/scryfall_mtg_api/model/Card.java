package com.github.scryfall_mtg_api.model;

import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "mtg_cards")
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String cardName;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "mtg_card_types", joinColumns = @JoinColumn(name = "card_id"))
    @Column(name = "card_type")
    @Enumerated(EnumType.STRING)
    private Set<Type> cardType;
    @Column(columnDefinition = "TEXT")
    private String cardText;
    private String manaCost;
    @Embedded()
    private PricesCard cardPrice;

    public Card(CardData cardData) {
        this.cardName = cardData.name();
        this.cardType = Type.fromString(cardData.type());
        this.cardText = cardData.text();
        this.manaCost = cardData.cost();
        this.cardPrice = cardData.price();
    }

    public Card() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public Set<Type> getCardType() {
        return cardType;
    }

    public void setCardType(Set<Type> cardType) {
        this.cardType = cardType;
    }

    public String getCardText() {
        return cardText;
    }

    public void setCardText(String cardText) {
        this.cardText = cardText;
    }

    public String getManaCost() {
        return manaCost;
    }

    public void setManaCost(String manaCost) {
        this.manaCost = manaCost;
    }

    public PricesCard getCardPrice() {
        return cardPrice;
    }

    public void setCardPrice(PricesCard cardPrice) {
        this.cardPrice = cardPrice;
    }

    @Override
    public String toString() {
        return "\nType = " + this.cardType +
                "\nName = " + this.cardName +
                "\nText = " + this.cardText +
                "\nMana Cost = " + this.manaCost +
                "\nCard Price = " + this.cardPrice;
    }
}