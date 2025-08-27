package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TempConverterTest {

    @Test
    void testCelsiusToFahrenheit() {
        TempConverter converter = new TempConverter();
        converter.setCelsius(0);
        assertEquals(32.0, converter.getFahrenheit(), 0.001);
    }

    @Test
    void testFahrenheitToCelsius() {
        TempConverter converter = new TempConverter();
        converter.setFahrenheit(212);
        assertEquals(100.0, converter.getCelsius(), 0.001);
    }

    @Test
    void testRoundTripConversion() {
        TempConverter converter = new TempConverter();
        converter.setCelsius(37);
        double f = converter.getFahrenheit();
        converter.setFahrenheit(f);
        assertEquals(37.0, converter.getCelsius(), 0.001);
    }

    @Test
    void testNegativeTemperature() {
        TempConverter converter = new TempConverter();
        converter.setCelsius(-40);
        assertEquals(-40, converter.getFahrenheit(), 0.001);
    }

    @Test
    void testDecimalTemperature() {
        TempConverter converter = new TempConverter();
        converter.setCelsius(36.6);
        assertEquals(97.88, converter.getFahrenheit(), 0.01);
    }

}
