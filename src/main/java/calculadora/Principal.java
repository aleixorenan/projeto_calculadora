package calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int opcao = -1;

        while (opcao != 0) {
            mostrarMenu();

            try {
                opcao = teclado.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero valido!");
                teclado.nextLine();
                continue;
            }

            if (opcao == 1) {
                fazerConta(teclado, calculadora);
            } else if (opcao != 0) {
                System.out.println("Opcao invalida");
            }
        }

        System.out.println("Saindo...");
        teclado.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n=== CALCULADORA ===");
        System.out.println("1 - Fazer conta");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    public static void fazerConta(Scanner teclado, Calculadora calculadora) {
        try {
            System.out.print("Primeiro numero: ");
            int primeiroNumero = teclado.nextInt();
            System.out.print("Segundo numero: ");
            int segundoNumero = teclado.nextInt();
            System.out.print("Operacao (+ - * /): ");
            String operacao = teclado.next();

            double resultado = calculadora.calc(primeiroNumero, segundoNumero, operacao);
            System.out.println("Resultado: " + resultado);
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas numeros inteiros!");
            teclado.nextLine();
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
