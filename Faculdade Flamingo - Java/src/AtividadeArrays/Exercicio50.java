package AtividadeArrays;

import java.util.Scanner;

public class Exercicio50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] estoque = new int[3][5];
        int[] totalLojas = new int[3];
        int[] totalProdutos = new int[5];

        for (int i = 0; i < 3; i++) {
            System.out.println("Loja " + (i + 1));

            for (int j = 0; j < 5; j++) {
                System.out.print("Quantidade do produto " + (j + 1) + ": ");
                estoque[i][j] = sc.nextInt();

                totalLojas[i] += estoque[i][j];
                totalProdutos[j] += estoque[i][j];
            }
        }

        int maiorLoja = 0;

        System.out.println("\nTotal de produtos por loja:");

        for (int i = 0; i < 3; i++) {
            System.out.println("Loja " + (i + 1) + ": " + totalLojas[i]);

            if (totalLojas[i] > totalLojas[maiorLoja]) {
                maiorLoja = i;
            }
        }

        System.out.println("\nTotal de cada produto:");

        for (int j = 0; j < 5; j++) {
            System.out.println("Produto " + (j + 1) + ": " + totalProdutos[j]);
        }

        System.out.println("\nLoja com maior estoque: Loja " + (maiorLoja + 1));
        System.out.println("Quantidade total: " + totalLojas[maiorLoja]);

        sc.close();
    }
}