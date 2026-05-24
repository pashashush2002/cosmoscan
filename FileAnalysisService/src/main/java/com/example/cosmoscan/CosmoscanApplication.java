package com.example.cosmoscan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class CosmoscanApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(CosmoscanApplication.class, args);
        context.getBean(Rest.class);
	}

}
