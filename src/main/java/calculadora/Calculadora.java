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
            r = (double) a / b;
        }

        return r;
    }
}
