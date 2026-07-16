package com.cognizant.dn5.xmlconfig;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class XMLConfigApplication {
    public static void main(String[] args) {
        // Load beans from XML
        try (ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            System.out.println("=== Loading Country Beans from XML Config ===");

            Country india = (Country) ctx.getBean("india");
            System.out.println("Bean 'india': " + india);

            Country usa = (Country) ctx.getBean("usa");
            System.out.println("Bean 'usa': " + usa);
        }
    }
}
