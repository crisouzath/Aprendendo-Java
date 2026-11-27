package Exercicios45;
public class Exercicio45 {
    public static void main(String[] args) {
        double valorCompra = 450.00;

        double percentualDesconto;

        if (valorCompra <= 100) {
            percentualDesconto = 0;
        } else if (valorCompra <= 300) {
            percentualDesconto = 0.05;
        } else if (valorCompra <= 500) {
            percentualDesconto = 0.10;
        } else {
            percentualDesconto = 0.15;
        }

        double valorDesconto = valorCompra * percentualDesconto;
        double valorFinal = valorCompra - valorDesconto;

        System.out.println("Valor original: R$ " + valorCompra);
        System.out.println("Desconto: " + (percentualDesconto * 100) + "%");
        System.out.println("Valor do desconto: R$ " + valorDesconto);
        System.out.println("Valor final: R$ " + valorFinal);
    }
}
