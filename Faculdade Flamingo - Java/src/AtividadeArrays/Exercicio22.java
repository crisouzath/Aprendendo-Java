package AtividadeArrays;

import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array1 = new int[5];
        int[] array2 = new int[5];
        boolean iguais = true;

        for (int i = 0; i < 5; i++) {
            System.out.print("Valor do primeiro array: ");
            array1[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("Valor do segundo array: ");
            array2[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (array1[i] != array2[i]) {
                iguais = false;
            }
        }

        if (iguais) {
            System.out.println("Os arrays são iguais.");
        } else {
            System.out.println("Os arrays são diferentes.");
        }

        sc.close();
    }
}