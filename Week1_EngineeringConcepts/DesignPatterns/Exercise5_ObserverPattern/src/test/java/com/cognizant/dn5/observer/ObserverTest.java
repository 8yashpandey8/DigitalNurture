package com.cognizant.dn5.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {
    @Test
    void testObserverPattern() {
        WeatherData weatherData = new WeatherData();
        CurrentConditionsDisplay display = new CurrentConditionsDisplay(weatherData);
        
        weatherData.setMeasurements(80, 65, 30.4f);
        
        assertEquals(80.0f, display.getTemperature());
        assertEquals(65.0f, display.getHumidity());
        
        weatherData.setMeasurements(82, 70, 29.2f);
        assertEquals(82.0f, display.getTemperature());
    }
}
