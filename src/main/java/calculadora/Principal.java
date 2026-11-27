package calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora c = new Calculadora();
        int op = -1;

        while (op != 0) {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1 - Fazer conta");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            try {
                op = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero valido!");
                sc.nextLine();
                continue;
            }

            if (op == 1) {
                try {
                    System.out.print("Primeiro numero: ");
                    int n1 = sc.nextInt();
                    System.out.print("Segundo numero: ");
                    int n2 = sc.nextInt();
                    System.out.print("Operacao (+ - * /): ");
                    String o = sc.next();

                    double r = c.calc(n1, n2, o);
                    System.out.println("Resultado: " + r);
                } catch (InputMismatchException e) {
                    System.out.println("Digite apenas numeros inteiros!");
                    sc.nextLine();
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (op != 0) {
                System.out.println("Opcao invalida");
            }
        }

        System.out.println("Saindo...");
        sc.close();
    }
}
