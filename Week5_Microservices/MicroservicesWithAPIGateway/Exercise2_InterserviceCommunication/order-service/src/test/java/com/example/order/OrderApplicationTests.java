package com.example.order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.web.client.RestTemplate;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class OrderApplicationTests {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @MockBean
    private RestTemplate restTemplate;

    @Test
    void testPlaceOrderInStock() {
        when(restTemplate.getForObject("http://localhost:8082/api/inventory/PROD-1", Boolean.class))
            .thenReturn(true);
            
        String response = testRestTemplate.getForObject("/api/orders/place/PROD-1", String.class);
        assertEquals("Order placed successfully for PROD-1", response);
    }
    
    @Test
    void testPlaceOrderOutOfStock() {
        when(restTemplate.getForObject("http://localhost:8082/api/inventory/PROD-2", Boolean.class))
            .thenReturn(false);
            
        String response = testRestTemplate.getForObject("/api/orders/place/PROD-2", String.class);
        assertEquals("Product PROD-2 is out of stock", response);
    }
}
