package com.github.scryfall_mtg_api.model;

import java.util.LinkedHashSet;
import java.util.Set;

public enum Type {
    LAND("land"),
    INSTANT("instant"),
    SORCERY("sorcery"),
    ARTIFACT("artifact"),
    CREATURE("creature"),
    ENCHANTMENT("enchantment"),
    PLANESWALKER("planeswalker"),
    BATTLE("battle"),
    KINDRED("kindred");

    private String cardType;

    private Type(String cardType) {
        this.cardType = cardType;
    }

    public static Set<Type> fromString(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Card type cannot be null or blank.");
        }
        String mainPart = text.split("//")[0].split("—")[0].trim();
        String[] words = mainPart.split("\\s+");

        Set<Type> foundTypes = new LinkedHashSet<>();

        for (String word : words) {
            for (Type typeCard : Type.values()) {
                if (typeCard.cardType.equalsIgnoreCase(word)) {
                    foundTypes.add(typeCard);
                }
            }
        }
        if (foundTypes.isEmpty()) {
            throw new IllegalArgumentException("No card type found for the provided string: " + text);
        }

        return foundTypes;
    }
}
