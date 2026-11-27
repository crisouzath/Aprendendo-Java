package AtividadeArrays;

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número: ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Qual número deseja pesquisar? ");
        int pesquisa = sc.nextInt();

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == pesquisa) {
                contador++;
            }
        }

        System.out.println("O número aparece " + contador + " vezes.");
        sc.close();
    }
}