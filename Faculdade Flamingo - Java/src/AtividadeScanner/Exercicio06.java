package AtividadeScanner;

// EXERCÍCIO 06 - CONVERSOR DE METROS

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a medida em metros: ");
        double metros = sc.nextDouble();

        double centimetros = metros * 100;

        System.out.println("Medida em centímetros: " + centimetros + " cm");

        sc.close();
    }
}