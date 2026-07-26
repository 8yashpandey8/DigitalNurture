package com.cognizant.dn5.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {
    @Test
    void testStrategyPattern() {
        ShoppingCart cart = new ShoppingCart();
        cart.setAmount(100);
        
        PaymentStrategy paypal = new PaypalStrategy("test@example.com", "password");
        assertTrue(cart.pay(paypal));
        
        PaymentStrategy cc = new CreditCardStrategy("John Doe", "1234", "123", "12/25");
        assertTrue(cart.pay(cc));
    }
}
