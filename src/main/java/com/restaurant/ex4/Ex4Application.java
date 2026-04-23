package com.restaurant.ex4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class Ex4Application {
    public static void main(String[] args) {
        SpringApplication.run(Ex4Application.class, args);
    }
}
