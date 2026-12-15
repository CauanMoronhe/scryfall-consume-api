package com.estudos_api.scryfall_mtg_consume;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.estudos_api.scryfall_mtg_consume.principal.Principal;

@SpringBootApplication
public class ScryfallMtgConsumeApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScryfallMtgConsumeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.exibeMenu();
	}
}
