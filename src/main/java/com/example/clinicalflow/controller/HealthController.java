package com.example.clinicalflow.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> healthCheck() {
        return Map.of("message", "Clinical Patient Flow API is running");
    }
}
