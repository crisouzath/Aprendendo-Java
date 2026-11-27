package AtividadeScanner;

// EXERCÍCIO 04 - PRODUTO COMPRADO

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String produto = sc.nextLine();

        System.out.print("Valor unitário: ");
        double valor = sc.nextDouble();

        System.out.print("Quantidade comprada: ");
        int quantidade = sc.nextInt();

        double total = valor * quantidade;

        System.out.println("Produto: " + produto);
        System.out.printf("Valor total: R$ %.2f%n", total);

        sc.close();
    }
}
