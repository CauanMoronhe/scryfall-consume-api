package com.estudos_api.scryfall_mtg_consume.principal;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import com.estudos_api.scryfall_mtg_consume.model.CardData;
import com.estudos_api.scryfall_mtg_consume.service.ConsumeApi;
import com.estudos_api.scryfall_mtg_consume.service.DataConvert;

public class Principal {

    ConsumeApi consume = new ConsumeApi();
    DataConvert conversor = new DataConvert();
    Scanner input = new Scanner(System.in);

    List<CardData> cardList = new ArrayList<>();

    private String json;

    private final String SEARCH_BASE_URL = "https://api.scryfall.com/cards/named?fuzzy=";

    public void exibeMenu() {
        var menuOption = "-1";
        while (!menuOption.equals("0")) {
            System.out.println("""
                    ********** MENU OPTION **********

                    1. Add a card to search list
                    2. Search list of cards
                    3. Clear list
                    0. Exit

                    *********************************
                    """);

            System.out.print("Option: ");
            menuOption = input.nextLine();
            switch (menuOption) {
                case "1" -> addToCardList();
                case "2" -> {
                    showListCards();
                    if (!cardList.isEmpty()) {
                        subMenuList();
                    }
                }
                case "3" -> clearList();
                case "0" -> clearConsoleSO();
                default -> System.out.println("Invalid Option! Try again.");
            }
        }
    }

    public void addToCardList() {
        clearConsoleSO();
        System.out.print("Type a card in english to add to list: ");
        var cardOption = URLEncoder.encode(input.nextLine().trim(), StandardCharsets.UTF_8);
        var adressApi = SEARCH_BASE_URL + cardOption;
        json = consume.obtainData(adressApi);
        var cardFilter = conversor.obtainData(json, CardData.class);
        cardList.add(cardFilter);
    }

    public void showListCards() {
        if (cardList.isEmpty()) {
            clearConsoleSO();
            System.out.println("The list is empty!");
        } else {
            clearConsoleSO();
            cardList.stream()
                    .sorted(Comparator.comparing(CardData::name, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)))
                    .forEach(System.out::println);
        }
    }

    public void clearList() {
        clearConsoleSO();
        cardList.clear();
        System.out.println("The list is now empty");
    }

    public static void clearConsoleSO() {
        try {
            String os = System.getProperty("os.name");
            ProcessBuilder pb = os.contains("Windows")
                    ? new ProcessBuilder("cmd", "/c", "cls")
                    : new ProcessBuilder("clear");

            pb.inheritIO().start().waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void subMenuList() {
        var anotherMenuOption = "-1";
        while (!anotherMenuOption.equals("1") && !anotherMenuOption.equals("2")) {
            System.out.println("""
                    ******* SELECT ONE OPTION *******

                    1. Clear list
                    2. Return to menu

                    *********************************
                    """);

            System.out.print("Option: ");
            anotherMenuOption = input.nextLine();
            switch (anotherMenuOption) {
                case "1" -> clearList();
                case "2" -> clearConsoleSO();
                default -> System.out.println("Invalid Option! Try again");
            }
        }
    }
}
