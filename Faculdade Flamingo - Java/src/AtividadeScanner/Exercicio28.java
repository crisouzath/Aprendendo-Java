package AtividadeScanner;

// EXERCÍCIO 28 - CAIXA ELETRÔNICO

import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o saldo da conta: ");
        double saldo = sc.nextDouble();

        System.out.print("Digite o valor do saque: ");
        double saque = sc.nextDouble();

        if (saque <= saldo) {
            double saldoRestante = saldo - saque;

            System.out.println("Saque realizado com sucesso.");
            System.out.printf("Saldo restante: R$ %.2f%n", saldoRestante);
        } else {
            System.out.println("Saldo insuficiente.");
        }

        sc.close();
    }
}
