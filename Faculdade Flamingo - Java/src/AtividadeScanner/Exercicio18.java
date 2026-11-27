package AtividadeScanner;

// EXERCÍCIO 18 - PRESENÇA MÍNIMA

import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a porcentagem de presença: ");
        double presenca = sc.nextDouble();

        if (presenca >= 75) {
            System.out.println("Presença suficiente.");
        }

        sc.close();
    }
}