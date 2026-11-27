package AtividadeClasses;

public class Exercicio37 {

    static class ContaBancaria {
        String titular;
        double saldo;

        public void sacar(double valor) {
            if (valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque realizado");
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.titular = "João";
        conta.saldo = 1000;

        conta.sacar(300);
        System.out.println("Saldo: R$ " + conta.saldo);

        conta.sacar(1500);
        System.out.println("Saldo: R$ " + conta.saldo);
    }
}