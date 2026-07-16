package com.cognizant.dn5.jpa;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CountryService {
    private final CountryRepository repository;

    public CountryService(CountryRepository repository) {
        this.repository = repository;
    }

    public Country save(Country country) { return repository.save(country); }

    @Transactional(readOnly = true)
    public Optional<Country> findByCode(String code) { return repository.findByCode(code); }

    @Transactional(readOnly = true)
    public List<Country> findAll() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public List<Country> searchByName(String name) { return repository.findByNameContainingIgnoreCase(name); }

    public void deleteById(Long id) { repository.deleteById(id); }

    public Country updateName(String code, String newName) {
        Country country = repository.findByCode(code)
            .orElseThrow(() -> new RuntimeException("Country not found: " + code));
        country.setName(newName);
        return repository.save(country);
    }
}
