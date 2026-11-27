package calculadora;

public class Calculadora {

    public double calc(int a, int b, String op) {
        double r = 0;

        if (op.equals("+")) {
            r = a + b;
        } else if (op.equals("-")) {
            r = a - b;
        } else if (op.equals("*")) {
            r = a * b;
        } else if (op.equals("/")) {
            if (b == 0) {
                throw new ArithmeticException("Erro: nao e possivel dividir por zero");
            } else {
                r = (double) a / b;
            }
        } else {
            throw new IllegalArgumentException("Erro: operacao invalida");
        }

        return r;
    }
}
