package AtividadeScanner;

// EXERCÍCIO 47 - CARDÁPIO DA LANCHONETE

import java.util.Scanner;

public class Exercicio47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CARDÁPIO =====");
        System.out.println("1 - Hambúrguer: R$ 25,00");
        System.out.println("2 - Pizza: R$ 40,00");
        System.out.println("3 - Salada: R$ 18,00");
        System.out.println("4 - Refrigerante: R$ 8,00");

        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();

        System.out.print("Digite a quantidade: ");
        int quantidade = sc.nextInt();

        double preco;

        switch (opcao) {
            case 1 -> preco = 25;
            case 2 -> preco = 40;
            case 3 -> preco = 18;
            case 4 -> preco = 8;
            default -> {
                System.out.println("Opção inválida.");
                sc.close();
                return;
            }
        }

        double total = preco * quantidade;

        System.out.printf("Valor total do pedido: R$ %.2f%n", total);

        sc.close();
    }
}
