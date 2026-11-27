package AtividadeArrays;

import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];
        int[] dobros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número: ");
            numeros[i] = sc.nextInt();
            dobros[i] = numeros[i] * 2;
        }

        System.out.println("Array original e array dobrado:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] + " -> " + dobros[i]);
        }

        sc.close();
    }
}