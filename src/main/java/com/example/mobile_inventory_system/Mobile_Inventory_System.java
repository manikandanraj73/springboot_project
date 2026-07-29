package com.example.mobile_inventory_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Mobile_Inventory_System {

	public static void main(String[] args) {
		SpringApplication.run(Mobile_Inventory_System.class, args);
	}

}
