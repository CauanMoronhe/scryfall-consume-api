# Scryfall MTG API Consumer

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?style=flat&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=flat&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Wrapper-C71A36?style=flat&logo=apachemaven&logoColor=white)
![Jackson](https://img.shields.io/badge/Jackson-3.3.1-000000?style=flat)

A **Java & Spring Boot** command-line application that consumes the public [Scryfall REST API](https://scryfall.com/docs/api) to search for **Magic: The Gathering** cards, organize them into an alphabetically sorted search list, inspect pricing and marketplace links directly from the terminal, and model card data for **PostgreSQL** persistence with **Spring Data JPA**.

Built as a hands-on study project focusing on REST API consumption with Java's `HttpClient`, JSON deserialization with Jackson 3, Java Records, Stream sorting, and JPA/Hibernate entity mapping.

---

## Features

- **Fuzzy Card Search**: Search for any Magic: The Gathering card by its English name (supports fuzzy matching via Scryfall) and add it to your session search list.
- **Sorted Card List View**: Display all searched cards sorted alphabetically (case-insensitive) using Java Streams. Each card shows:
  - Card name and official Scryfall URL
  - Mana cost, card type line, and oracle text
  - Market prices (USD, USD Foil, and MTGO Tix)
  - Direct purchase links (TCGplayer, Cardmarket, and Cardhoarder)
- **List Management & Submenu**: Clear the card list at any time from the main menu or directly from the list submenu, with automatic cross-platform console clearing.
- **Interactive Terminal Menu**: Simple CLI flow powered by Spring Boot's `CommandLineRunner` and modern Java `switch` syntax.
- **JPA & PostgreSQL Persistence Layer**: `Card` entity mapped to PostgreSQL (`mtg_cards`) with Spring Data JPA (`CardRepository`), embedded `PricesCard` pricing data, and multi-type card parsing (`Set<Type>`) supporting complex Scryfall type lines (e.g., `Artifact Creature — Golem`, `Legendary Creature — Elf Druid`, and double-faced cards).

---

## Tech Stack

| Technology | Version / Details |
| --- | --- |
| **Java** | 25 (`java.net.http.HttpClient`, Records, Streams, Text Blocks) |
| **Spring Boot** | 4.2.1 (`spring-boot-starter`, `spring-boot-starter-data-jpa`, `CommandLineRunner`) |
| **Database** | PostgreSQL (`org.postgresql:postgresql`, Hibernate JPA) |
| **Jackson Databind** | 3.3.1 (`tools.jackson.databind.ObjectMapper`) |
| **Build Tool** | Apache Maven (via included Maven Wrapper) |
| **External API** | [Scryfall API](https://api.scryfall.com) |

---

## Project Structure

```text
scryfall-mtg-api/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/main/
    ├── resources/
    │   └── application.properties           # PostgreSQL & Hibernate JPA configuration
    └── java/com/github/scryfall_mtg_api/
        ├── ScryfallMtgConsumeApplication.java   # Application entry point (CommandLineRunner)
        ├── main/
        │   └── Main.java                        # Interactive CLI menu and user workflows
        ├── service/
        │   ├── ConsumeApi.java                  # HTTP client wrapper for Scryfall requests
        │   ├── IDataConvert.java                # Generic JSON deserialization interface
        │   └── DataConvert.java                 # Jackson-based JSON-to-Record converter
        ├── repository/
        │   └── CardRepository.java              # Spring Data JPA repository for Card
        └── model/
            ├── Card.java                        # JPA entity mapped to mtg_cards
            ├── Type.java                        # Card type enum with multi-type parser
            ├── CardData.java                    # Card metadata DTO record
            ├── PricesCard.java                  # @Embeddable card pricing record (USD, Foil, Tix)
            └── PurchaseUris.java                # Marketplace purchase URLs record
```

---

## Scryfall Endpoint Used

| Feature | Method | Endpoint |
| --- | --- | --- |
| Fuzzy Card Search | `GET` | `https://api.scryfall.com/cards/named?fuzzy={name}` |

> **Note:** Requests include a custom `User-Agent` (`Scryfall-consumeApi/v1`) and `Accept: */*` header in accordance with the [Scryfall API guidelines](https://scryfall.com/docs/api).

---

## Getting Started

### Prerequisites

- **JDK 25** or higher installed and configured in your `PATH`
- **PostgreSQL** running locally with a database named `scryfall_mtg`
- **Git** (to clone the repository)
- Internet connection to reach `https://api.scryfall.com`

### Running the Application

1. **Clone the repository:**

   ```bash
   git clone https://github.com/CauanMoronhe/scryfall-consume-api.git
   cd scryfall-consume-api
   ```

2. **Configure the database:**

   Create the `scryfall_mtg` database in PostgreSQL and set the `DB_PASSWORD` environment variable with your PostgreSQL password (optionally override `DB_HOST`, `DB_NAME`, and `DB_USER`, which default to `localhost`, `scryfall_mtg`, and `postgres` in `src/main/resources/application.properties`).

   - **Windows (PowerShell):**
     ```powershell
     $env:DB_PASSWORD="your_postgres_password"
     ```
   - **Linux / macOS:**
     ```bash
     export DB_PASSWORD="your_postgres_password"
     ```

3. **Run with the Maven Wrapper:**

   - **Windows (PowerShell / CMD):**
     ```powershell
     .\mvnw.cmd spring-boot:run
     ```
   - **Linux / macOS:**
     ```bash
     ./mvnw spring-boot:run
     ```

---

## Usage Example

When the application starts, the interactive menu is displayed in the console:

```text
********** MENU OPTION **********

1. Add a card to search list
2. Search list of cards
3. Clear list
0. Exit

*********************************
Option: 1
Type a card in english to add to list: Black Lotus
```

Selecting option `2` displays all added cards sorted alphabetically, followed by the list submenu:

```text
Name: Black Lotus
More infos: https://scryfall.com/card/...
Mana Cost: {0}
Type: Artifact
Text Box: {T}, Sacrifice this artifact: Add three mana of any one color.
Price: USD: ...
USD Foil: null
Tix: ...
Purchase: TCG Player: https://...
Card Market: https://...
Card Hoarder: https://...

******* SELECT ONE OPTION *******

1. Clear list
2. Return to menu

*********************************
Option:
```

---

## Acknowledgements

- Card data and prices are provided by the [Scryfall API](https://scryfall.com/docs/api).
- *Magic: The Gathering* is a trademark of Wizards of the Coast LLC. This project is an unofficial educational project and is not affiliated with Wizards of the Coast or Scryfall.

---

## Author

**Cauan Moronhe** — [@CauanMoronhe](https://github.com/CauanMoronhe)
