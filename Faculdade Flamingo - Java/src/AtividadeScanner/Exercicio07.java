package AtividadeScanner;

// EXERCÍCIO 07 - SALÁRIO POR HORA

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? ");
        double valorHora = sc.nextDouble();

        System.out.print("Quantas horas trabalhou no mês? ");
        double horas = sc.nextDouble();

        double salario = valorHora * horas;

        System.out.printf("Salário bruto: R$ %.2f%n", salario);

        sc.close();
    }
}
