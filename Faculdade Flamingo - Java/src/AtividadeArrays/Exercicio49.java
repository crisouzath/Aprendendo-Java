package AtividadeArrays;

import java.util.Scanner;

public class Exercicio49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] vendas = new double[3][4];
        double[] totais = new double[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Venda do vendedor " + (i + 1) + ": ");
                vendas[i][j] = sc.nextDouble();
                totais[i] += vendas[i][j];
            }
        }

        int maiorVendedor = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Total do vendedor " + (i + 1) + ": " + totais[i]);

            if (totais[i] > totais[maiorVendedor]) {
                maiorVendedor = i;
            }
        }

        System.out.println("Vendedor que mais vendeu: " + (maiorVendedor + 1));
        System.out.println("Total vendido: " + totais[maiorVendedor]);

        sc.close();
    }
}