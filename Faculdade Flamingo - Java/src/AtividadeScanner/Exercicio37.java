package AtividadeScanner;

// EXERCÍCIO 37 - DESCONTO PROGRESSIVO

import java.util.Scanner;

public class Exercicio37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        double percentual;

        if (valor <= 100) {
            percentual = 0;
        } else if (valor <= 300) {
            percentual = 0.05;
        } else if (valor <= 500) {
            percentual = 0.10;
        } else {
            percentual = 0.15;
        }

        double desconto = valor * percentual;
        double valorFinal = valor - desconto;

        System.out.printf("Valor original: R$ %.2f%n", valor);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor final: R$ %.2f%n", valorFinal);

        sc.close();
    }
}
