package AtividadeScanner;

// EXERCÍCIO 25 - PODE DIRIGIR?

import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.print("Você possui CNH? (true/false): ");
        boolean cnh = sc.nextBoolean();

        if (idade >= 18 && cnh) {
            System.out.println("Pode dirigir.");
        } else {
            System.out.println("Não pode dirigir.");
        }

        sc.close();
    }
}
