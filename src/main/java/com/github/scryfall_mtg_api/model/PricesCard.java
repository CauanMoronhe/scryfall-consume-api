package com.github.scryfall_mtg_api.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Embeddable;

@Embeddable()
@JsonIgnoreProperties(ignoreUnknown = true)
public record PricesCard(
    @JsonAlias("usd") String dolar,
    @JsonAlias("usd_foil") String dolarFoil,
    @JsonAlias("tix") String tixPrice) {
    
        @Override
        public final String toString() {
            return """
            USD: %s
            USD Foil: %s
            Tix: %s
            """.formatted(dolar, dolarFoil, tixPrice);
        }
}
