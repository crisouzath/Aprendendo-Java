package AtividadeScanner;

// EXERCÍCIO 49 - POSTO DE COMBUSTÍVEL

import java.util.Scanner;

public class Exercicio49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== POSTO DE COMBUSTÍVEL =====");
        System.out.println("1 - Gasolina: R$ 5,80");
        System.out.println("2 - Etanol: R$ 4,20");
        System.out.println("3 - Diesel: R$ 6,00");

        System.out.print("Escolha o combustível: ");
        int opcao = sc.nextInt();

        System.out.print("Quantidade de litros: ");
        double litros = sc.nextDouble();

        double preco;

        switch (opcao) {
            case 1 -> preco = 5.80;
            case 2 -> preco = 4.20;
            case 3 -> preco = 6.00;
            default -> {
                System.out.println("Opção inválida.");
                sc.close();
                return;
            }
        }

        double total = preco * litros;

        System.out.printf("Valor total a pagar: R$ %.2f%n", total);

        sc.close();
    }
}
