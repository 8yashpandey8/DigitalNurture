package com.example.restwebservices.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    
    // Exercise 3: HelloWorld REST
    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World!";
    }
}
