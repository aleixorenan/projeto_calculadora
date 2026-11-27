package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TesteCalculadora {

    Calculadora calculadora = new Calculadora();

    @Test
    public void testeSoma() {
        double resultado = calculadora.calc(20, 4, "+");
        System.out.println("Soma: 20 + 4 | esperado: 24.0 | obtido: " + resultado);
        assertEquals(24.0, resultado);
    }

    @Test
    public void testeSubtracao() {
        double resultado = calculadora.calc(20, 4, "-");
        System.out.println("Subtracao: 20 - 4 | esperado: 16.0 | obtido: " + resultado);
        assertEquals(16.0, resultado);
    }

    @Test
    public void testeMultiplicacao() {
        double resultado = calculadora.calc(20, 4, "*");
        System.out.println("Multiplicacao: 20 * 4 | esperado: 80.0 | obtido: " + resultado);
        assertEquals(80.0, resultado);
    }

    @Test
    public void testeDivisao() {
        double resultado = calculadora.calc(20, 4, "/");
        System.out.println("Divisao: 20 / 4 | esperado: 5.0 | obtido: " + resultado);
        assertEquals(5.0, resultado);
    }

    @Test
    public void testeDivisaoComVirgula() {
        double resultado = calculadora.calc(9, 2, "/");
        System.out.println("Divisao: 9 / 2 | esperado: 4.5 | obtido: " + resultado);
        assertEquals(4.5, resultado);
    }

    @Test
    public void testeDivisaoPorZero() {
        ArithmeticException erro = assertThrows(ArithmeticException.class, () -> {
            calculadora.calc(20, 0, "/");
        });
        System.out.println("Divisao por zero: 20 / 0 | esperado: Erro: nao e possivel dividir por zero | obtido: " + erro.getMessage());
        assertEquals("Erro: nao e possivel dividir por zero", erro.getMessage());
    }

    @Test
    public void testeOperacaoInvalida() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calc(20, 4, "%");
        });
        System.out.println("Operacao invalida: 20 % 4 | esperado: Erro: operacao invalida | obtido: " + erro.getMessage());
        assertEquals("Erro: operacao invalida", erro.getMessage());
    }

    @Test
    public void testeOperacaoInvalidaComLetra() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calc(20, 4, "x");
        });
        System.out.println("Operacao invalida: 20 x 4 | esperado: Erro: operacao invalida | obtido: " + erro.getMessage());
        assertEquals("Erro: operacao invalida", erro.getMessage());
    }
}
