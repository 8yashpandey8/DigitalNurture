package com.example.order.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {
    
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/api/orders/place/{productCode}")
    public String placeOrder(@PathVariable String productCode) {
        String inventoryUrl = "http://localhost:8082/api/inventory/" + productCode;
        Boolean inStock = restTemplate.getForObject(inventoryUrl, Boolean.class);
        
        if (Boolean.TRUE.equals(inStock)) {
            return "Order placed successfully for " + productCode;
        } else {
            return "Product " + productCode + " is out of stock";
        }
    }
}
