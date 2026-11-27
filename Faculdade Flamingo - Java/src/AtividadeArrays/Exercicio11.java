package AtividadeArrays;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[5];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome do aluno: ");
            nomes[i] = sc.nextLine();
        }

        System.out.print("Qual nome deseja pesquisar? ");
        String pesquisa = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < nomes.length; i++) {
            if (pesquisa.equalsIgnoreCase(nomes[i])) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println("Nome encontrado!");
        } else {
            System.out.println("Nome não encontrado.");
        }

        sc.close();
    }
}