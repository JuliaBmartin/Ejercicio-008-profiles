package com.example.block3_profiles;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main implements CommandLineRunner {

	public static void main(String[] args) {

		SpringApplication.run(Main.class, args);
	}

	@Value("${bd.url}")
	private String bdUrl;

	@Override
	public void run(String... args) {

		System.out.println("Valor de bd.url: " + bdUrl);
	}

}
