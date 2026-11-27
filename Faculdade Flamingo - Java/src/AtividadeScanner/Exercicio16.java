package AtividadeScanner;
// EXERCÍCIO 16 - VELOCIDADE DO CARRO

import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a velocidade do veículo: ");
        double velocidade = sc.nextDouble();

        if (velocidade > 80) {
            System.out.println("Você foi multado.");
        }

        sc.close();
    }
}