package AtividadeClasses;

public class Exercicio07 {

    static class ContaBancaria {
        String titular;
        int numeroConta;
        double saldo;
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.titular = "Maria";
        conta.numeroConta = 12345;
        conta.saldo = 2500;

        System.out.println("Titular: " + conta.titular);
        System.out.println("Conta: " + conta.numeroConta);
        System.out.println("Saldo: R$ " + conta.saldo);
    }
}