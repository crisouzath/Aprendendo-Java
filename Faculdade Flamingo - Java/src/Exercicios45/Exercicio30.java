package Exercicios45;

public class Exercicio30 {
    public static void main(String[] args) {
        int tipoCliente = 4;
        double valorCompra = 500.00;
        double desconto = 0;

        if (tipoCliente == 1) {
            desconto = 0;
        } else if (tipoCliente == 2) {
            desconto = 0.05;
        } else if (tipoCliente == 3) {
            desconto = 0.10;
        } else if (tipoCliente == 4) {
            desconto = 0.15;
        }

        double valorDesconto = valorCompra * desconto;
        double valorFinal = valorCompra - valorDesconto;

        System.out.println("Valor final: R$ " + valorFinal);
    }
}
