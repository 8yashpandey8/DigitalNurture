package com.cognizant.dn5.jpa;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CountryRepositoryTest {

    @Autowired
    private CountryRepository repository;

    @Test
    void save_andFindByCode_returnsCorrectCountry() {
        repository.save(new Country("IND", "India", "New Delhi", 1_400_000_000L));

        Optional<Country> found = repository.findByCode("IND");
        assertTrue(found.isPresent());
        assertEquals("India", found.get().getName());
    }

    @Test
    void findByNameContaining_isCaseInsensitive() {
        repository.save(new Country("USA", "United States", "Washington", 331_000_000L));
        repository.save(new Country("GBR", "United Kingdom", "London", 67_000_000L));

        var results = repository.findByNameContainingIgnoreCase("united");
        assertEquals(2, results.size());
    }

    @Test
    void findAll_returnsAllSavedEntities() {
        repository.save(new Country("FRA", "France", "Paris", 68_000_000L));
        repository.save(new Country("DEU", "Germany", "Berlin", 84_000_000L));
        assertEquals(2, repository.findAll().size());
    }
}
