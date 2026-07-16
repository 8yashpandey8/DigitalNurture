package com.cognizant.dn5.di;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DIApplication {
    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(DIApplication.class, args);

        System.out.println("=== Dependency Injection Demo ===");

        ConstructorInjectedService ctorService = ctx.getBean(ConstructorInjectedService.class);
        System.out.println(ctorService.getMessage("welcome"));

        SetterInjectedService setterService = ctx.getBean(SetterInjectedService.class);
        System.out.println(setterService.getMessage("goodbye"));
    }
}
