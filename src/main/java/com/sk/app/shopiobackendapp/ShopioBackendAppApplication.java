package com.sk.app.shopiobackendapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ShopioBackendAppApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ShopioBackendAppApplication.class, args);
    }
    
}
