package com.cognizant.dn5.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BasicSpringApplication {
    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(BasicSpringApplication.class, args);

        GreetingService greetingService = ctx.getBean(GreetingService.class);
        System.out.println(greetingService.greet("Cognizant DN5 Developer"));

        System.out.println("\nBeans in the IoC container:");
        String[] beanNames = ctx.getBeanDefinitionNames();
        int count = 0;
        for (String name : beanNames) {
            if (name.startsWith("com.cognizant")) {
                System.out.println("  >> " + name);
                count++;
            }
        }
        System.out.println("Total application beans: " + count);
    }
}
