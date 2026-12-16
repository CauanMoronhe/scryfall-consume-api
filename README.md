# Scryfall MTG API Consumer

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?style=flat&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Wrapper-C71A36?style=flat&logo=apachemaven&logoColor=white)
![Jackson](https://img.shields.io/badge/Jackson-3.3.1-000000?style=flat)

A **Java & Spring Boot** command-line application that consumes the public [Scryfall REST API](https://scryfall.com/docs/api) to search for **Magic: The Gathering** cards, organize them into an alphabetically sorted search list, and inspect pricing and marketplace links directly from the terminal.

Built as a hands-on study project focusing on REST API consumption with Java's `HttpClient`, JSON deserialization with Jackson 3, Java Records, and Stream sorting.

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

---

## Tech Stack

| Technology | Version / Details |
| --- | --- |
| **Java** | 25 (`java.net.http.HttpClient`, Records, Streams, Text Blocks) |
| **Spring Boot** | 4.2.0 (`spring-boot-starter`, `CommandLineRunner`) |
| **Jackson Databind** | 3.3.1 (`tools.jackson.databind.ObjectMapper`) |
| **Build Tool** | Apache Maven (via included Maven Wrapper) |
| **External API** | [Scryfall API](https://api.scryfall.com) |

---

## Project Structure

```text
scryfall-mtg-consume/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/main/java/com/estudos_api/scryfall_mtg_consume/
    ├── ScryfallMtgConsumeApplication.java   # Application entry point (CommandLineRunner)
    ├── principal/
    │   └── Principal.java                   # Interactive CLI menu and user workflows
    ├── service/
    │   ├── ConsumeApi.java                  # HTTP client wrapper for Scryfall requests
    │   ├── IDataConvert.java                # Generic JSON deserialization interface
    │   └── DataConvert.java                 # Jackson-based JSON-to-Record converter
    └── model/
        ├── CardData.java                    # Card metadata record
        ├── PricesCard.java                  # Card pricing record (USD, Foil, Tix)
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
- **Git** (to clone the repository)
- Internet connection to reach `https://api.scryfall.com`

### Running the Application

1. **Clone the repository:**

   ```bash
   git clone https://github.com/CauanMoronhe/scryfall-consume-api.git
   cd scryfall-consume-api
   ```

2. **Run with the Maven Wrapper:**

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
