import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários para a classe Calculadora.
 */
public class CalculadoraTest {
    private final Calculadora calc = new Calculadora();

    @Test
    public void testSoma() {
        assertEquals(5, calc.calcular(2, 3, "+"));
    }

    @Test
    public void testSubtracao() {
        assertEquals(1, calc.calcular(4, 3, "-"));
    }

    @Test
    public void testMultiplicacao() {
        assertEquals(6, calc.calcular(2, 3, "*"));
    }

    @Test
    public void testDivisao() {
        assertEquals(2, calc.calcular(6, 3, "/"));
    }

    @Test
    public void testDivisaoPorZero() {
        assertThrows(ArithmeticException.class, () -> {
            calc.calcular(5, 0, "/");
        });
    }

    @Test
    public void testOperacaoInvalida() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calcular(5, 5, "%");
        });
    }
}