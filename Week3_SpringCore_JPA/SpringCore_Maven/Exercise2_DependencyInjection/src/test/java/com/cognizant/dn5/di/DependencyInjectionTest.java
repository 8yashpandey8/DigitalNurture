package com.cognizant.dn5.di;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DependencyInjectionTest {

    @Autowired ConstructorInjectedService constructorService;
    @Autowired SetterInjectedService setterService;

    @Test
    void constructorInjection_worksCorrectly() {
        String msg = constructorService.getMessage("welcome");
        assertTrue(msg.contains("Constructor-DI"));
        assertTrue(msg.contains("Welcome"));
    }

    @Test
    void setterInjection_worksCorrectly() {
        String msg = setterService.getMessage("goodbye");
        assertTrue(msg.contains("Setter-DI"));
        assertTrue(msg.contains("Thank you"));
    }
}
