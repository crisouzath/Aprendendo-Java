package AtividadeArrays;

import java.util.Scanner;

public class Exercicio41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite um valor: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Diagonal secundária:");

        for (int i = 0; i < 3; i++) {
            System.out.println(matriz[i][2 - i]);
        }

        sc.close();
    }
}