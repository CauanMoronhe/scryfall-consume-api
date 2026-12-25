package com.github.scryfall_mtg_api.main;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.github.scryfall_mtg_api.model.Card;
import com.github.scryfall_mtg_api.model.CardData;
import com.github.scryfall_mtg_api.repository.CardRepository;
import com.github.scryfall_mtg_api.service.ConsumeApi;
import com.github.scryfall_mtg_api.service.DataConvert;

public class Main {

    ConsumeApi consume = new ConsumeApi();
    DataConvert conversor = new DataConvert();
    Scanner input = new Scanner(System.in);

    private String json;

    private final String SEARCH_BASE_URL = "https://api.scryfall.com/cards/named?fuzzy=";

    private CardRepository repository;

    public Main(CardRepository repository) {
        this.repository = repository;
    }

    public void exibeMenu() {
        var menuOption = "-1";
        while (!menuOption.equals("0")) {
            System.out.println("""
                    ********** MENU OPTION **********

                    1. Add a card the shopping cart
                    2. Search card shopping cart
                    3. Remove one card
                    4. Clear cart
                    0. Exit

                    *********************************
                    """);

            System.out.print("Option: ");
            menuOption = input.nextLine();
            switch (menuOption) {
                case "1" -> addToCardList();
                case "2" -> showListCards();
                case "3" -> removeOneCard();
                case "4" -> clearShoppingCart();
                case "0" -> clearConsoleSO();
                default -> System.out.println("Invalid Option! Try again.");
            }
        }
    }

    public void addToCardList() {
        clearConsoleSO();
        System.out.print("Type a card in english to add to the shopping cart: ");
        var cardOption = URLEncoder.encode(input.nextLine().trim(), StandardCharsets.UTF_8);
        var adressApi = SEARCH_BASE_URL + cardOption;
        json = consume.obtainData(adressApi);
        var cardFilter = conversor.obtainData(json, CardData.class);
        Card card = new Card(cardFilter);
        repository.save(card);
    }

    public void showListCards() {
        clearConsoleSO();
        List<Card> cards = repository.findAll();
        if (cards.isEmpty()) {
            System.out.println("The shopping cart is empty!");
        } else {
            cards.stream()
                    .sorted(Comparator.comparing(Card::getCardName))
                    .forEach(System.out::println);
            subMenuList();
        }
    }

    public void removeOneCard() {
        clearConsoleSO();
        List<Card> cards = repository.findAll();
        if (cards.isEmpty()) {
            System.out.println("The shopping cart is empty!");
        } else {
            cards.stream()
                    .sorted(Comparator.comparing(Card::getCardName))
                    .forEach(System.out::println);
            System.out.print("Type the name of the card you want to remove: ");
            var optionRemove = input.nextLine();
            clearConsoleSO();
            Optional<Card> card = repository.findByCardNameIgnoreCase(optionRemove);
            if (!card.isPresent()) {
                System.out.println("Card not found");
            } else {
                repository.delete(card.get());
                System.out.println("Card removed from the shopping cart!");
            }
        }
    }

    public void clearShoppingCart() {
        clearConsoleSO();
        repository.deleteAll();
        System.out.println("The shopping cart is now empty");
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

                    1. Remove one card
                    2. Clear list
                    3. Return to menu

                    *********************************
                    """);

            System.out.print("Option: ");
            anotherMenuOption = input.nextLine();
            switch (anotherMenuOption) {
                case "1" -> removeOneCard();
                case "2" -> clearShoppingCart();
                case "3" -> clearConsoleSO();
                default -> System.out.println("Invalid Option! Try again");
            }
        }
    }
}
