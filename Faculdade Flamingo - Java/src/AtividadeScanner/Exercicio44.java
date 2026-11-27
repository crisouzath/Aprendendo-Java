package AtividadeScanner;

// EXERCÍCIO 44 - FRETE COM TERNÁRIO

import java.util.Scanner;

public class Exercicio44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double compra = sc.nextDouble();

        double frete = compra >= 150 ? 0 : 20;

        System.out.printf("Valor do frete: R$ %.2f%n", frete);

        sc.close();
    }
}
