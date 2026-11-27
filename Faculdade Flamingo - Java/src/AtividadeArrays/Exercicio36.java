package AtividadeArrays;

import java.util.Scanner;

public class Exercicio36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][4];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite um valor: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        for (int j = 0; j < 4; j++) {
            int somaColuna = 0;

            for (int i = 0; i < 3; i++) {
                somaColuna += matriz[i][j];
            }

            System.out.println("Soma da coluna " + j + ": " + somaColuna);
        }

        sc.close();
    }
}