package com.github.scryfall_mtg_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.github.scryfall_mtg_api.main.Main;

@SpringBootApplication
public class ScryfallMtgConsumeApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScryfallMtgConsumeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Main principal = new Main();
		principal.exibeMenu();
	}
}
