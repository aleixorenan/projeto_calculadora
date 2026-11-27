package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Testes unitarios da classe Calculadora.
 * Cada teste mostra no console a entrada, o resultado esperado e o obtido.
 *
 * @author Renan Jorge Aleixo
 * @version 2.0
 */
public class TesteCalculadora {

    /** Calculadora usada nos testes. */
    Calculadora calculadora = new Calculadora();

    /** Testa a soma 20 + 4. */
    @Test
    public void testeSoma() {
        double resultado = calculadora.calc(20, 4, "+");
        System.out.println("Soma: 20 + 4 | esperado: 24.0 | obtido: " + resultado);
        assertEquals(24.0, resultado);
    }

    /** Testa a subtracao 20 - 4. */
    @Test
    public void testeSubtracao() {
        double resultado = calculadora.calc(20, 4, "-");
        System.out.println("Subtracao: 20 - 4 | esperado: 16.0 | obtido: " + resultado);
        assertEquals(16.0, resultado);
    }

    /** Testa a multiplicacao 20 * 4. */
    @Test
    public void testeMultiplicacao() {
        double resultado = calculadora.calc(20, 4, "*");
        System.out.println("Multiplicacao: 20 * 4 | esperado: 80.0 | obtido: " + resultado);
        assertEquals(80.0, resultado);
    }

    /** Testa a divisao 20 / 4. */
    @Test
    public void testeDivisao() {
        double resultado = calculadora.calc(20, 4, "/");
        System.out.println("Divisao: 20 / 4 | esperado: 5.0 | obtido: " + resultado);
        assertEquals(5.0, resultado);
    }

    /** Testa uma divisao com resultado decimal (9 / 2). */
    @Test
    public void testeDivisaoComVirgula() {
        double resultado = calculadora.calc(9, 2, "/");
        System.out.println("Divisao: 9 / 2 | esperado: 4.5 | obtido: " + resultado);
        assertEquals(4.5, resultado);
    }

    /** Testa se a divisao por zero e impedida. */
    @Test
    public void testeDivisaoPorZero() {
        ArithmeticException erro = assertThrows(ArithmeticException.class, () -> {
            calculadora.calc(20, 0, "/");
        });
        System.out.println("Divisao por zero: 20 / 0 | esperado: Erro: nao e possivel dividir por zero | obtido: " + erro.getMessage());
        assertEquals("Erro: nao e possivel dividir por zero", erro.getMessage());
    }

    /** Testa uma operacao invalida (%). */
    @Test
    public void testeOperacaoInvalida() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calc(20, 4, "%");
        });
        System.out.println("Operacao invalida: 20 % 4 | esperado: Erro: operacao invalida | obtido: " + erro.getMessage());
        assertEquals("Erro: operacao invalida", erro.getMessage());
    }

    /** Testa uma operacao invalida usando letra (x). */
    @Test
    public void testeOperacaoInvalidaComLetra() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calc(20, 4, "x");
        });
        System.out.println("Operacao invalida: 20 x 4 | esperado: Erro: operacao invalida | obtido: " + erro.getMessage());
        assertEquals("Erro: operacao invalida", erro.getMessage());
    }
}
