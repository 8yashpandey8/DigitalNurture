package com.cognizant.dn5.spring;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    public String greet(String name) {
        return "Hello, " + name + "! Welcome to Spring Boot 3.x IoC container.";
    }
}
