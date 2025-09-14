import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraIMCTest {

    @Test
    void testClassificarIMC() {
        assertEquals("Abaixo do peso", CalculadoraIMC.classificarIMC(50, 1.70));
        assertEquals("Normal", CalculadoraIMC.classificarIMC(65, 1.70));
        assertEquals("Sobrepeso", CalculadoraIMC.classificarIMC(80, 1.70));
        assertEquals("Obesidade", CalculadoraIMC.classificarIMC(95, 1.70));
    }
}
