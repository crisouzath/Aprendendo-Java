package AtividadeScanner;

// EXERCÍCIO 50 - PLANO DE ASSINATURA

import java.util.Scanner;

public class Exercicio50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== PLANOS DE ASSINATURA =====");
        System.out.println("1 - Básico: R$ 29,90 por mês");
        System.out.println("2 - Intermediário: R$ 59,90 por mês");
        System.out.println("3 - Premium: R$ 99,90 por mês");

        System.out.print("Escolha seu plano: ");
        int opcao = sc.nextInt();

        System.out.print("Quantidade de meses: ");
        int meses = sc.nextInt();

        String nomePlano;
        double valorMensal;

        switch (opcao) {
            case 1 -> {
                nomePlano = "Básico";
                valorMensal = 29.90;
            }
            case 2 -> {
                nomePlano = "Intermediário";
                valorMensal = 59.90;
            }
            case 3 -> {
                nomePlano = "Premium";
                valorMensal = 99.90;
            }
            default -> {
                System.out.println("Plano inválido.");
                sc.close();
                return;
            }
        }

        double valorSemDesconto = valorMensal * meses;
        double desconto = meses >= 12 ? valorSemDesconto * 0.10 : 0;
        double valorFinal = valorSemDesconto - desconto;

        System.out.println("\n===== RESUMO DO CONTRATO =====");
        System.out.println("Plano: " + nomePlano);
        System.out.printf("Valor mensal: R$ %.2f%n", valorMensal);
        System.out.println("Quantidade de meses: " + meses);
        System.out.printf("Valor sem desconto: R$ %.2f%n", valorSemDesconto);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor final do contrato: R$ %.2f%n", valorFinal);

        sc.close();
    }
}
