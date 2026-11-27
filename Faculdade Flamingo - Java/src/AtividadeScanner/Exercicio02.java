package AtividadeScanner;

// EXERCÍCIO 02 - CADASTRO SIMPLES DE ALUNO

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Nota final: ");
        double nota = sc.nextDouble();

        System.out.println("O aluno " + nome + " tem " + idade +
                " anos e obteve nota " + nota + ".");

        sc.close();
    }
}
