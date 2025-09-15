package org.unittest;

public class CalculadoraIMC {

    public static float calcularIMC(float peso, float altura) {
        return peso / (altura * altura);
    }

    public static String classificarIMC(float imc) {
        if (imc < 18.5f) {
            return "Abaixo do peso";
        } else if (imc < 25f) {
            return "Normal";
        } else if (imc < 30f) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }
}
