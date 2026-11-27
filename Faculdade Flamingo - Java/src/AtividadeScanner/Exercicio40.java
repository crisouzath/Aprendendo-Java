package AtividadeScanner;

// EXERCÍCIO 40 - TIPO DE CLIENTE

import java.util.Scanner;

public class Exercicio40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o total gasto no mês: ");
        double total = sc.nextDouble();

        if (total <= 100) {
            System.out.println("Cliente comum.");
        } else if (total <= 500) {
            System.out.println("Cliente bronze.");
        } else if (total <= 1000) {
            System.out.println("Cliente prata.");
        } else {
            System.out.println("Cliente ouro.");
        }

        sc.close();
    }
}