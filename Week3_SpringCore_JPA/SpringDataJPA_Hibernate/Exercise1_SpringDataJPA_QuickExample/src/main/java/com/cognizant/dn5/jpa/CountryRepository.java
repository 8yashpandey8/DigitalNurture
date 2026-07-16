package com.cognizant.dn5.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    Optional<Country> findByCode(String code);
    List<Country> findByNameContainingIgnoreCase(String name);

    @Query("SELECT c FROM Country c WHERE c.population > :minPop ORDER BY c.population DESC")
    List<Country> findByPopulationGreaterThan(long minPop);
}
