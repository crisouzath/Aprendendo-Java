package AtividadeClasses;

public class Exercicio46 {

    static class ContaBancaria {
        String titular;
        double saldo;
    }

    static class Banco {
        public void transferir(ContaBancaria origem, ContaBancaria destino, double valor) {
            if (origem.saldo >= valor) {
                origem.saldo -= valor;
                destino.saldo += valor;
                System.out.println("Transferência realizada");
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        ContaBancaria conta2 = new ContaBancaria();

        conta1.titular = "João";
        conta1.saldo = 1000;

        conta2.titular = "Maria";
        conta2.saldo = 500;

        Banco banco = new Banco();

        banco.transferir(conta1, conta2, 300);

        System.out.println("Saldo de João: R$ " + conta1.saldo);
        System.out.println("Saldo de Maria: R$ " + conta2.saldo);
    }
}