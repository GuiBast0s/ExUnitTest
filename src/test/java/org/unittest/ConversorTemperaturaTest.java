package org.unittest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversorTemperaturaTest {

    @Test
    void testCelsiusParaFahrenheit() {
        assertEquals(32, ConversorTemperatura.celsiusParaFahrenheit(0));
        assertEquals(212, ConversorTemperatura.celsiusParaFahrenheit(100));
        assertEquals(98.6, ConversorTemperatura.celsiusParaFahrenheit(37), 0.1);
    }

    @Test
    void testFahrenheitParaCelsius() {
        assertEquals(0, ConversorTemperatura.fahrenheitParaCelsius(32));
        assertEquals(100, ConversorTemperatura.fahrenheitParaCelsius(212));
        assertEquals(37, ConversorTemperatura.fahrenheitParaCelsius(98.6F), 0.1);
    }
}

