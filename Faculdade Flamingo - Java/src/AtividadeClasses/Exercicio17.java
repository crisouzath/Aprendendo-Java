package AtividadeClasses;

public class Exercicio17 {

    static class ContaBancaria {
        String titular;
        double saldo;

        public boolean temSaldo() {
            return saldo > 0;
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.titular = "Maria";
        conta.saldo = 500;

        System.out.println("Tem saldo: " + conta.temSaldo());
    }
}