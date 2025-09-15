package org.unittest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraIMCTest {

    // Teste para o método calcularIMC
    @Test
    public void deveCalcularOIMCCorretamente() {
        float peso = 70.0f;
        float altura = 1.75f;
        float imcEsperado = 22.857143f; // Valor aproximado
        float imcCalculado = CalculadoraIMC.calcularIMC(peso, altura);
        assertEquals(imcEsperado, imcCalculado, 0.001f);
    }

    // Teste para o método classificarIMC
    @Test
    public void deveClassificarOIMCAbaixoDoPeso() {
        float imc = 17.5f;
        String classificacao = CalculadoraIMC.classificarIMC(imc);
        assertEquals("Abaixo do peso", classificacao);
    }

    @Test
    public void deveClassificarOIMCNormal() {
        // Primeiro, calcula o IMC
        float peso = 70.0f;
        float altura = 1.75f;
        float imc = CalculadoraIMC.calcularIMC(peso, altura);

        // Depois, usa o resultado para classificar
        String classificacao = CalculadoraIMC.classificarIMC(imc);
        assertEquals("Normal", classificacao);
    }
}
