package AtividadeScanner;

// EXERCÍCIO 29 - DESCONTO NA COMPRA

import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        double valorFinal;

        if (valor >= 200) {
            valorFinal = valor * 0.90;
        } else {
            valorFinal = valor;
        }

        System.out.printf("Valor final da compra: R$ %.2f%n", valorFinal);

        sc.close();
    }
}