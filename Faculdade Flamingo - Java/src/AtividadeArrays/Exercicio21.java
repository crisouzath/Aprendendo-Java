package AtividadeArrays;

import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] soma = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Valor do primeiro array: ");
            array1[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("Valor do segundo array: ");
            array2[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            soma[i] = array1[i] + array2[i];
            System.out.println("Soma da posição " + i + ": " + soma[i]);
        }

        sc.close();
    }
}