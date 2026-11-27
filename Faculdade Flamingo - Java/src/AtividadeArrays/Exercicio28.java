package AtividadeArrays;

import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[5];
        double[] notas = new double[5];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome do aluno: ");
            nomes[i] = sc.nextLine();

            System.out.print("Nota do aluno: ");
            notas[i] = sc.nextDouble();
            sc.nextLine();
        }

        System.out.println("Relatório:");

        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Nome: " + nomes[i]);
            System.out.println("Nota: " + notas[i]);

            if (notas[i] >= 7) {
                System.out.println("Situação: Aprovado");
            } else {
                System.out.println("Situação: Reprovado");
            }
        }

        sc.close();
    }
}