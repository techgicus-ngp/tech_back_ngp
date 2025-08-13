package com.nagpurproperty.NagpurProperty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NagpurPropertyApplication {
	public static void main(String[] args) {
		SpringApplication.run(NagpurPropertyApplication.class, args);
		System.out.println("Welocme to Nagpur Property");

	}

}
