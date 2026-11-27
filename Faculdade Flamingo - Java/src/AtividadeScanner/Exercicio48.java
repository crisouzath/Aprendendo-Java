package AtividadeScanner;

// EXERCÍCIO 48 - CALCULADORA SIMPLES

import java.util.Scanner;

public class Exercicio48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double numero1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double numero2 = sc.nextDouble();

        System.out.println("===== CALCULADORA =====");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");

        System.out.print("Escolha uma operação: ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1 -> System.out.println("Resultado: " + (numero1 + numero2));
            case 2 -> System.out.println("Resultado: " + (numero1 - numero2));
            case 3 -> System.out.println("Resultado: " + (numero1 * numero2));
            case 4 -> {
                if (numero2 != 0) {
                    System.out.println("Resultado: " + (numero1 / numero2));
                } else {
                    System.out.println("Não é possível dividir por zero.");
                }
            }
            default -> System.out.println("Operação inválida.");
        }

        sc.close();
    }
}