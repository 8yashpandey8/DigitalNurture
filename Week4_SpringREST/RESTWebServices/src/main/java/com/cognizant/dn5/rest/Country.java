package com.cognizant.dn5.rest;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min = 2, max = 3)
    @Column(nullable = false, unique = true)
    private String code;

    @NotBlank
    @Column(nullable = false)
    private String name;

    private String capital;
    private Long population;

    public Country() {}
    public Country(String code, String name, String capital, Long population) {
        this.code = code; this.name = name; this.capital = capital; this.population = population;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }
    public Long getPopulation() { return population; }
    public void setPopulation(Long population) { this.population = population; }
}
