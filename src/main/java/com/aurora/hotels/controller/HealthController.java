package com.aurora.hotels.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Simple HTTP endpoint for verifying that the application is running. */
@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> health() {
        // Map.of creates an unmodifiable map; Jackson serializes it to JSON.
        return Map.of("application", "aurora-hotels", "status", "UP");
    }
}
