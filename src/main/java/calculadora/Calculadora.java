package calculadora;

/**
 * Classe da calculadora do FinançApp.
 * Faz as operacoes basicas: soma, subtracao, multiplicacao e divisao.
 *
 * @author Renan Jorge Aleixo
 * @version 2.0
 */
public class Calculadora {

    /** Mensagem de erro quando tenta dividir por zero. */
    public static final String ERRO_DIVISAO_ZERO = "Erro: nao e possivel dividir por zero";

    /** Mensagem de erro quando a operacao nao e +, -, * ou /. */
    public static final String ERRO_OPERACAO_INVALIDA = "Erro: operacao invalida";

    /**
     * Metodo principal da calculadora. Verifica qual e a operacao
     * e chama o metodo certo para fazer a conta.
     *
     * @param a primeiro numero
     * @param b segundo numero
     * @param op operacao que vai ser feita (+, -, * ou /)
     * @return o resultado da conta
     * @throws ArithmeticException se for divisao e o b for zero
     * @throws IllegalArgumentException se a operacao nao existir
     */
    public double calc(int a, int b, String op) {
        switch (op) {
            case "+":
                return somar(a, b);
            case "-":
                return subtrair(a, b);
            case "*":
                return multiplicar(a, b);
            case "/":
                return dividir(a, b);
            default:
                // qualquer coisa diferente das 4 operacoes cai aqui
                throw new IllegalArgumentException(ERRO_OPERACAO_INVALIDA);
        }
    }

    /**
     * Soma dois numeros.
     *
     * @param num1 primeiro numero
     * @param num2 segundo numero
     * @return num1 + num2
     */
    public double somar(int num1, int num2) {
        return num1 + num2;
    }

    /**
     * Subtrai o segundo numero do primeiro.
     *
     * @param num1 primeiro numero
     * @param num2 segundo numero
     * @return num1 - num2
     */
    public double subtrair(int num1, int num2) {
        return num1 - num2;
    }

    /**
     * Multiplica dois numeros.
     *
     * @param num1 primeiro numero
     * @param num2 segundo numero
     * @return num1 * num2
     */
    public double multiplicar(int num1, int num2) {
        return num1 * num2;
    }

    /**
     * Divide o primeiro numero pelo segundo.
     *
     * @param num1 dividendo
     * @param num2 divisor (nao pode ser zero)
     * @return num1 / num2 (com casas decimais)
     * @throws ArithmeticException se num2 for zero
     */
    public double dividir(int num1, int num2) {
        // impede a divisao por zero
        if (num2 == 0) {
            throw new ArithmeticException(ERRO_DIVISAO_ZERO);
        }
        // converte para double para nao perder a parte decimal (ex: 9 / 2 = 4.5)
        return (double) num1 / num2;
    }
}
