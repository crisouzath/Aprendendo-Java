package AtividadeScanner;

// EXERCÍCIO 23 - COMPRA APROVADA

import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o saldo do cliente: ");
        double saldo = sc.nextDouble();

        System.out.print("Digite o valor do produto: ");
        double valor = sc.nextDouble();

        if (saldo >= valor) {
            System.out.println("Compra aprovada.");
        } else {
            System.out.println("Saldo insuficiente.");
        }

        sc.close();
    }
}
