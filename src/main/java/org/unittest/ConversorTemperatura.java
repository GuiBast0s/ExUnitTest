package org.unittest;

public class ConversorTemperatura {

    public static float celsiusParaFahrenheit(float celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static float fahrenheitParaCelsius(float fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
