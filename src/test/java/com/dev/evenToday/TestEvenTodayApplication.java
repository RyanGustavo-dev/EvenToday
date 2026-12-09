package com.dev.evenToday;

import org.springframework.boot.SpringApplication;

public class TestEvenTodayApplication {

	public static void main(String[] args) {
		SpringApplication.from(EvenTodayApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
