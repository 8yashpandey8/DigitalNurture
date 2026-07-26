package com.cognizant.dn5.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {
    @Test
    void testDecoratorPattern() {
        Coffee coffee = new SimpleCoffee();
        assertEquals(1.0, coffee.getCost(), 0.001);
        assertEquals("Simple Coffee", coffee.getDescription());
        
        coffee = new MilkDecorator(coffee);
        assertEquals(1.5, coffee.getCost(), 0.001);
        assertEquals("Simple Coffee, Milk", coffee.getDescription());
        
        coffee = new SugarDecorator(coffee);
        assertEquals(1.7, coffee.getCost(), 0.001);
        assertEquals("Simple Coffee, Milk, Sugar", coffee.getDescription());
    }
}
