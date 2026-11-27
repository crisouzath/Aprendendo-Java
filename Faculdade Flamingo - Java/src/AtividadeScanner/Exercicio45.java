package AtividadeScanner;

// EXERCÍCIO 45 - BÔNUS SALARIAL

import java.util.Scanner;

public class Exercicio45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário do funcionário: ");
        double salario = sc.nextDouble();

        double bonus = salario < 3000 ? 500 : 200;
        double total = salario + bonus;

        System.out.printf("Salário: R$ %.2f%n", salario);
        System.out.printf("Bônus: R$ %.2f%n", bonus);
        System.out.printf("Total: R$ %.2f%n", total);

        sc.close();
    }
}
