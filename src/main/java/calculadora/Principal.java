package calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe que roda a calculadora no console, com um menu simples.
 *
 * @author Renan Jorge Aleixo
 * @version 2.0
 */
public class Principal {

    /**
     * Inicia o programa e mostra o menu ate o usuario escolher sair.
     *
     * @param args argumentos da linha de comando (nao usados)
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int opcao = -1;

        while (opcao != 0) {
            mostrarMenu();

            // se digitar letra no menu, mostra o erro e volta pro menu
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

    /**
     * Mostra as opcoes do menu.
     */
    public static void mostrarMenu() {
        System.out.println("\n=== CALCULADORA ===");
        System.out.println("1 - Fazer conta");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    /**
     * Le os numeros e a operacao digitados e mostra o resultado.
     * Os erros sao tratados aqui para o programa nao parar.
     *
     * @param teclado Scanner usado para ler o que o usuario digita
     * @param calculadora calculadora que vai fazer a conta
     */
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
            // usuario digitou algo que nao e numero inteiro
            System.out.println("Digite apenas numeros inteiros!");
            teclado.nextLine();
        } catch (ArithmeticException | IllegalArgumentException e) {
            // divisao por zero ou operacao invalida: mostra a mensagem do erro
            System.out.println(e.getMessage());
        }
    }
}
