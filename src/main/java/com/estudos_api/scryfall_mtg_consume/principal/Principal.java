package com.estudos_api.scryfall_mtg_consume.principal;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import com.estudos_api.scryfall_mtg_consume.model.CardData;
import com.estudos_api.scryfall_mtg_consume.service.ConsumeApi;
import com.estudos_api.scryfall_mtg_consume.service.DataConvert;

public class Principal {

    ConsumeApi consume = new ConsumeApi();
    DataConvert conversor = new DataConvert();
    Scanner input = new Scanner(System.in);

    private String json;

    private final String SEARCH_BASE_URL = "https://api.scryfall.com/cards/named?fuzzy=";
    private final String ARTIST_BASE_URL = "https://api.scryfall.com/catalog/artist-names";
    private final String CARDS_BASE_URL = "https://api.scryfall.com/catalog/card-names";

    public void exibeMenu() {
        var menuOption = -1;
        while (menuOption != 0) {
            System.out.println("""
                *** SELECT ONE OPTION ***

                1. Search a Card
                2. All cards Catalog
                3. Artist Catalog
                0. Exit

                *************************
                """);

            System.out.print("Option: ");
            menuOption = input.nextInt();
            input.nextLine();
            switch (menuOption) {
                case 1:
                    searchCard();
                    break;
                case 2:
                    catalogCards();
                    break;
                case 3:
                    artistCatalog();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid Option! Try again.");
            }
        }
    }

    public void searchCard() {
        System.out.print("Type a card in english to search: \n");
        var cardOption = URLEncoder.encode(input.nextLine().trim(), StandardCharsets.UTF_8);
        var adressApi = SEARCH_BASE_URL + cardOption;
        var json = consume.obtainData(adressApi);
        var cardFilter = conversor.obtainData(json, CardData.class);
        System.out.println(cardFilter);
    }

    public void catalogCards() {
        json = consume.obtainData(CARDS_BASE_URL);
        System.out.println(json);
    }

    public void artistCatalog() {
        json = consume.obtainData(ARTIST_BASE_URL);
        System.out.println(json);
    }
}
