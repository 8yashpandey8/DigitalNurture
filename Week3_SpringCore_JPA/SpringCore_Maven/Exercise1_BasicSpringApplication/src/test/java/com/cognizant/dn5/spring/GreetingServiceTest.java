package com.cognizant.dn5.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GreetingServiceTest {

    @Autowired
    private GreetingService greetingService;

    @Test
    void greet_returnsWelcomeMessage() {
        String result = greetingService.greet("Alice");
        assertTrue(result.contains("Alice"));
        assertTrue(result.contains("Hello"));
    }
}
