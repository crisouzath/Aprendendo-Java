package AtividadeScanner;

// EXERCÍCIO 10 - DADOS DE UM FUNCIONÁRIO

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do funcionário: ");
        String nome = sc.nextLine();

        System.out.print("Cargo: ");
        String cargo = sc.nextLine();

        System.out.print("Salário: ");
        double salario = sc.nextDouble();

        System.out.print("Está ativo? (true/false): ");
        boolean ativo = sc.nextBoolean();

        System.out.println("\n===== FUNCIONÁRIO =====");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.printf("Salário: R$ %.2f%n", salario);
        System.out.println("Ativo: " + ativo);

        sc.close();
    }
}