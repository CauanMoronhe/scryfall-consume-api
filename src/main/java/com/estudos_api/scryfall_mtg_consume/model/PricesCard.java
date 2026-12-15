package com.estudos_api.scryfall_mtg_consume.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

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
