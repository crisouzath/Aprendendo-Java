package AtividadeScanner;

// EXERCÍCIO 17 - COMPRA COM DESCONTO

import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        if (valor >= 100) {
            System.out.println("Cliente ganhou desconto.");
        }

        sc.close();
    }
}