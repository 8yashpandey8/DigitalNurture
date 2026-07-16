package com.cognizant.dn5.rest;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloWorldController {

    @GetMapping("/hello")
    public Map<String, Object> helloWorld() {
        return Map.of(
            "message", "Hello World",
            "timestamp", LocalDateTime.now().toString(),
            "status", "success"
        );
    }

    @GetMapping("/hello/{name}")
    public Map<String, String> helloName(@PathVariable String name) {
        return Map.of(
            "message", "Hello, " + name + "!",
            "from", "Spring Boot REST API"
        );
    }
}
