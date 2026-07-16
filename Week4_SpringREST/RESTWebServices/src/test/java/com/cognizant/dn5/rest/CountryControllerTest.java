package com.cognizant.dn5.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CountryController.class)
class CountryControllerTest {

    @Autowired MockMvc mockMvc;
    @MockBean CountryRepository repository;

    @Test
    void getAllCountries_returns200WithList() throws Exception {
        when(repository.findAll()).thenReturn(List.of(
            new Country("IND", "India", "New Delhi", 1_400_000_000L)
        ));

        mockMvc.perform(get("/api/countries"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].code").value("IND"));
    }

    @Test
    void getByCode_notFound_returns404() throws Exception {
        when(repository.findByCodeIgnoreCase("XYZ")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/countries/code/XYZ"))
            .andExpect(status().isNotFound());
    }

    @Test
    void createCountry_returns201() throws Exception {
        Country india = new Country("IND", "India", "New Delhi", 1_400_000_000L);
        when(repository.save(any())).thenReturn(india);

        mockMvc.perform(post("/api/countries")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"code\":\"IND\",\"name\":\"India\",\"capital\":\"New Delhi\",\"population\":1400000000}"))
            .andExpect(status().isCreated());
    }
}
