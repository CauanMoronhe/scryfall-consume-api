package com.github.scryfall_mtg_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.github.scryfall_mtg_api.main.Main;
import com.github.scryfall_mtg_api.repository.CardRepository;

@SpringBootApplication
public class ScryfallMtgConsumeApplication implements CommandLineRunner{
	
	@Autowired
	private CardRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(ScryfallMtgConsumeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Main principal = new Main(repository);
		principal.exibeMenu();
	}
}
