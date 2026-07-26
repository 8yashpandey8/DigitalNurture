package com.cognizant.dn5.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComputerTest {
    @Test
    void testComputerBuilder() {
        Computer comp = new Computer.ComputerBuilder("500 GB", "2 GB")
                .setBluetoothEnabled(true)
                .setGraphicsCardEnabled(true)
                .build();
        
        assertEquals("500 GB", comp.getHdd());
        assertEquals("2 GB", comp.getRam());
        assertTrue(comp.isBluetoothEnabled());
        assertTrue(comp.isGraphicsCardEnabled());
    }
}
