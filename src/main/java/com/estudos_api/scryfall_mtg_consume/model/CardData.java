package com.estudos_api.scryfall_mtg_consume.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CardData(
    @JsonAlias("name") String name,
    @JsonAlias("scryfall_uri") String infoLink,
    @JsonAlias("mana_cost") String cost,
    @JsonAlias("type_line") String type,
    @JsonAlias("oracle_text") String text,
    @JsonAlias("prices") PricesCard price,
    @JsonAlias("purchase_uris") PurchaseUris purchaseLinks) {

    @Override
    public final String toString() {
        return """
        Name: %s
        More infos: %s
        Mana Cost: %s
        Type: %s
        Text Box: %s
        Price: %s
        Purchase: %s
        """.formatted(name, infoLink, cost, type, text, price, purchaseLinks);
    }
}
