package org.unitest;

public class Main {
    public static void main(String[] args) {
        ConversorTemperatura temp = new ConversorTemperatura();

        System.out.println("Celsius para faahrenheit: " + ConversorTemperatura.celsiusParaFahrenheit(30));  // 86.0
        System.out.println("Fahrenheit para celsius: " + ConversorTemperatura.fahrenheitParaCelsius(212));

        float imc1 = CalculadoraIMC.calcularIMC(50, 1.70f); // peso baixo
        System.out.println(imc1 + " -> " + CalculadoraIMC.classificarIMC(imc1));

        float imc2 = CalculadoraIMC.calcularIMC(68, 1.70f); // normal
        System.out.println(imc2 + " -> " + CalculadoraIMC.classificarIMC(imc2));

        float imc3 = CalculadoraIMC.calcularIMC(80, 1.70f); // sobrepeso
        System.out.println(imc3 + " -> " + CalculadoraIMC.classificarIMC(imc3));

        float imc4 = CalculadoraIMC.calcularIMC(95, 1.70f); // obesidade
        System.out.println(imc4 + " -> " + CalculadoraIMC.classificarIMC(imc4));
    }
}