package calculadora;

public class Calculadora {

    public static final String ERRO_DIVISAO_ZERO = "Erro: nao e possivel dividir por zero";
    public static final String ERRO_OPERACAO_INVALIDA = "Erro: operacao invalida";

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
                throw new IllegalArgumentException(ERRO_OPERACAO_INVALIDA);
        }
    }

    public double somar(int num1, int num2) {
        return num1 + num2;
    }

    public double subtrair(int num1, int num2) {
        return num1 - num2;
    }

    public double multiplicar(int num1, int num2) {
        return num1 * num2;
    }

    public double dividir(int num1, int num2) {
        if (num2 == 0) {
            throw new ArithmeticException(ERRO_DIVISAO_ZERO);
        }
        return (double) num1 / num2;
    }
}
