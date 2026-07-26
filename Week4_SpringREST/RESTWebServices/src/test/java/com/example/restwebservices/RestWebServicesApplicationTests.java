package com.example.restwebservices;
import com.example.restwebservices.entity.Country;
import com.example.restwebservices.repository.CountryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RestWebServicesApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CountryRepository repository;

    @Test
    void testHelloWorld() throws Exception {
        mockMvc.perform(get("/hello"))
               .andExpect(status().isOk())
               .andExpect(content().string("Hello World!"));
    }

    @Test
    void testGetCountryByCode() throws Exception {
        repository.save(new Country("US", "United States", "Washington D.C."));

        mockMvc.perform(get("/api/countries/US"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.name").value("United States"))
               .andExpect(jsonPath("$.capital").value("Washington D.C."));
    }
    
    @Test
    void testCountryNotFound() throws Exception {
        mockMvc.perform(get("/api/countries/XX"))
               .andExpect(status().isNotFound());
    }
}
