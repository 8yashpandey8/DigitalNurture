package com.cognizant.dn5.proxy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class ProxyImageTest {
    @Test
    void testProxyImage() {
        Image image = new ProxyImage("test.jpg");
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        // First display will load and display
        image.display();
        String output = outContent.toString();
        assertTrue(output.contains("Loading test.jpg"));
        assertTrue(output.contains("Displaying test.jpg"));
        
        outContent.reset();
        
        // Second display will only display
        image.display();
        output = outContent.toString();
        assertFalse(output.contains("Loading test.jpg"));
        assertTrue(output.contains("Displaying test.jpg"));
        
        System.setOut(System.out);
    }
}
