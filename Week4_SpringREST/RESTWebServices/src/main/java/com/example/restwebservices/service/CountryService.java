package com.example.restwebservices.service;
import com.example.restwebservices.entity.Country;
import com.example.restwebservices.exception.CountryNotFoundException;
import com.example.restwebservices.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CountryService {
    @Autowired
    private CountryRepository repository;

    public List<Country> getAllCountries() {
        return repository.findAll();
    }

    public Country getCountryByCode(String code) {
        return repository.findById(code)
            .orElseThrow(() -> new CountryNotFoundException("Country not found with code: " + code));
    }

    public Country addCountry(Country country) {
        return repository.save(country);
    }

    public Country updateCountry(String code, Country countryDetails) {
        Country country = getCountryByCode(code);
        country.setName(countryDetails.getName());
        country.setCapital(countryDetails.getCapital());
        return repository.save(country);
    }

    public void deleteCountry(String code) {
        Country country = getCountryByCode(code);
        repository.delete(country);
    }
}
