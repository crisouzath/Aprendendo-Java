package AtividadeClasses;

public class Exercicio36 {

    static class ContaBancaria {
        String titular;
        double saldo;

        public void depositar(double valor) {
            saldo += valor;
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.titular = "Maria";
        conta.saldo = 1000;

        System.out.println("Saldo antes: R$ " + conta.saldo);

        conta.depositar(500);

        System.out.println("Saldo depois: R$ " + conta.saldo);
    }
}