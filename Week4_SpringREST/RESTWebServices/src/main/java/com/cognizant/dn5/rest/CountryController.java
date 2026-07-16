package com.cognizant.dn5.rest;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryRepository repository;

    public CountryController(CountryRepository repository) {
        this.repository = repository;
    }

    // GET all countries
    @GetMapping
    public List<Country> getAllCountries() {
        return repository.findAll();
    }

    // Exercise 5: GET by code
    @GetMapping("/code/{code}")
    public ResponseEntity<Country> getByCode(@PathVariable String code) {
        Country country = repository.findByCodeIgnoreCase(code)
            .orElseThrow(() -> new CountryNotFoundException(code));
        return ResponseEntity.ok(country);
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<Country> getById(@PathVariable Long id) {
        Country country = repository.findById(id)
            .orElseThrow(() -> new CountryNotFoundException(id));
        return ResponseEntity.ok(country);
    }

    // POST - create
    @PostMapping
    public ResponseEntity<Country> createCountry(@RequestBody Country country) {
        Country saved = repository.save(country);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT - full update
    @PutMapping("/{id}")
    public ResponseEntity<Country> updateCountry(@PathVariable Long id, @RequestBody Country updated) {
        Country existing = repository.findById(id)
            .orElseThrow(() -> new CountryNotFoundException(id));
        existing.setCode(updated.getCode());
        existing.setName(updated.getName());
        existing.setCapital(updated.getCapital());
        existing.setPopulation(updated.getPopulation());
        return ResponseEntity.ok(repository.save(existing));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCountry(@PathVariable Long id) {
        if (!repository.existsById(id)) throw new CountryNotFoundException(id);
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
