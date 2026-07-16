package com.cognizant.dn5.jpa;

import jakarta.persistence.*;

@Entity
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 3)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column
    private String capital;

    @Column
    private Long population;

    protected Country() {}

    public Country(String code, String name, String capital, Long population) {
        this.code = code;
        this.name = name;
        this.capital = capital;
        this.population = population;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCapital() { return capital; }
    public Long getPopulation() { return population; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return String.format("Country{id=%d, code='%s', name='%s', capital='%s', population=%d}",
                id, code, name, capital, population);
    }
}
