package com.cognizant.dn5.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandTest {
    @Test
    void testCommandPattern() {
        Light light = new Light();
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        
        RemoteControl remote = new RemoteControl();
        
        remote.setCommand(lightOn);
        remote.pressButton();
        assertTrue(light.isOn());
        
        remote.setCommand(lightOff);
        remote.pressButton();
        assertFalse(light.isOn());
    }
}
