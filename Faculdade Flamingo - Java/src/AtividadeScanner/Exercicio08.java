package AtividadeScanner;

// EXERCÍCIO 08 - DOBRO E METADE

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero = sc.nextDouble();

        System.out.println("Dobro: " + (numero * 2));
        System.out.println("Metade: " + (numero / 2));

        sc.close();
    }
}