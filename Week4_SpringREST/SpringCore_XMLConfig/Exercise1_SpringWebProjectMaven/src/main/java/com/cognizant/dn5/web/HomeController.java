package com.cognizant.dn5.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HomeController {
    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "message", "Spring Web Project Maven skeleton is running!",
            "framework", "Spring Boot 3.x",
            "java", System.getProperty("java.version")
        );
    }
}
