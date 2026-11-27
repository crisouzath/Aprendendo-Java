package AtividadeClasses;

public class Exercicio26 {

    static class ContaBancaria {
        String titular;
        double saldo;

        public boolean podeSacar(double valorSaque) {
            return valorSaque <= saldo;
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.titular = "Maria";
        conta.saldo = 1000;

        System.out.println("Saque de R$ 500: " + conta.podeSacar(500));
        System.out.println("Saque de R$ 1500: " + conta.podeSacar(1500));
    }
}