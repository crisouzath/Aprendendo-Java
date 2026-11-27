package AtividadeArrays;

import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[4];
        double[][] notas = new double[4][3];

        for (int i = 0; i < 4; i++) {
            System.out.print("Nome do aluno: ");
            nomes[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.print("Digite a nota: ");
                notas[i][j] = sc.nextDouble();
            }
            sc.nextLine();
        }

        for (int i = 0; i < 4; i++) {
            double soma = 0;

            System.out.println("\nAluno: " + nomes[i]);

            for (int j = 0; j < 3; j++) {
                System.out.println("Nota " + (j + 1) + ": " + notas[i][j]);
                soma += notas[i][j];
            }

            double media = soma / 3;
            System.out.println("Média: " + media);

            if (media >= 7) {
                System.out.println("Situação: Aprovado");
            } else {
                System.out.println("Situação: Reprovado");
            }
        }

        sc.close();
    }
}