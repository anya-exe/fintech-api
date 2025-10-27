package com.fintech.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@Slf4j
@SpringBootApplication
public class FintechApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FintechApiApplication.class, args);

        log.info("\n========================================");
        log.info("🚀 Fintech API is running!");
        log.info("========================================");
        log.info("Health Check: http://localhost:8080/api/v1/health");
        log.info("Ping:         http://localhost:8080/api/v1/ping");
        log.info("Actuator:     http://localhost:8080/actuator/health");
        log.info("========================================\n");
    }
}