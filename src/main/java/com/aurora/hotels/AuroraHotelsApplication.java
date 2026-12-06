package com.aurora.hotels;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point: enables configuration, auto-configuration and component scanning. */
@SpringBootApplication
public class AuroraHotelsApplication {

    public static void main(String[] args) {
        // Initialize the Spring context and start the embedded HTTP server.
        SpringApplication.run(AuroraHotelsApplication.class, args);
    }
}
