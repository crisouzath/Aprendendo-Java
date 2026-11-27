package AtividadeScanner;

// EXERCÍCIO 03 - CALCULANDO IDADE APROXIMADA

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu ano de nascimento: ");
        int anoNascimento = sc.nextInt();

        int idade = 2026 - anoNascimento;

        System.out.println("Sua idade aproximada é " + idade + " anos.");

        sc.close();
    }
}
