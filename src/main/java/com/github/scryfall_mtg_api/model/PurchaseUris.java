package com.github.scryfall_mtg_api.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record PurchaseUris(
    @JsonAlias("tcgplayer") String tcgPlayerLink,
    @JsonAlias("cardmarket") String cardMarketLink,
    @JsonAlias("cardhoarder") String cardHoarderLink) {
        @Override
        public final String toString() {
            return """
            TCG Player: %s
            Card Market: %s
            Card Hoarder: %s
            """.formatted(tcgPlayerLink, cardMarketLink, cardHoarderLink);
        }
}
