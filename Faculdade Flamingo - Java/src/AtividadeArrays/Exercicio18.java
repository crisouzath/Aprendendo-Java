package AtividadeArrays;

import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[6];
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite uma nota: ");
            notas[i] = sc.nextDouble();
            soma += notas[i];
        }

        double maior = notas[0];
        double menor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }

            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        System.out.println("Média: " + soma / notas.length);
        sc.close();
    }
}