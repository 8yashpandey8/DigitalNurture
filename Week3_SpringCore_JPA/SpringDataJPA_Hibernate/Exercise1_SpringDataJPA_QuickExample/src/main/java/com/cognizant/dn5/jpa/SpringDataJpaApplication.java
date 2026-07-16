package com.cognizant.dn5.jpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDataJpaApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringDataJpaApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(CountryService countryService) {
        return args -> {
            System.out.println("=== Spring Data JPA Quick Example ===");

            // CREATE
            countryService.save(new Country("IND", "India", "New Delhi", 1_400_000_000L));
            countryService.save(new Country("USA", "United States", "Washington D.C.", 331_000_000L));
            countryService.save(new Country("GBR", "United Kingdom", "London", 67_000_000L));
            countryService.save(new Country("JPN", "Japan", "Tokyo", 125_000_000L));
            System.out.println("Saved 4 countries");

            // READ ALL
            System.out.println("\nAll countries:");
            countryService.findAll().forEach(System.out::println);

            // FIND BY CODE
            countryService.findByCode("IND").ifPresent(c ->
                System.out.println("\nFound by code IND: " + c));

            // SEARCH BY NAME
            System.out.println("\nSearch 'unit':");
            countryService.searchByName("unit").forEach(System.out::println);

            // UPDATE
            countryService.updateName("GBR", "Great Britain");
            System.out.println("\nAfter update GBR:");
            countryService.findByCode("GBR").ifPresent(System.out::println);

            // DELETE
            countryService.findByCode("JPN").ifPresent(c -> countryService.deleteById(c.getId()));
            System.out.println("\nAfter delete JPN, total: " + countryService.findAll().size());
        };
    }
}
