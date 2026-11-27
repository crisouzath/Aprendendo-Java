package Exercicios45;

public class Exercicio33 {
    public static void main(String[] args) {
        double saldo = 500.00;
        double valorProduto = 300.00;

        String resultado = saldo >= valorProduto
                ? "Compra aprovada"
                : "Saldo insuficiente";

        System.out.println(resultado);
    }
}
