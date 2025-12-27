package com.example.MoneyTransferApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MoneyTransferAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoneyTransferAppApplication.class, args);
	}

}
