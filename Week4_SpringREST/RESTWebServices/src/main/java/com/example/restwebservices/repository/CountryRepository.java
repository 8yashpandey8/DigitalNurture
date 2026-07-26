package com.example.restwebservices.repository;
import com.example.restwebservices.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, String> {
}
