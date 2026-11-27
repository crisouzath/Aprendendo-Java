package ProjetoContaBancaria.dominio;

public class ContaBancaria {

    // ATRIBUTOS PRIVADOS
    private String titular;
    private int numeroConta;
    private double saldo;

    // SET TITULAR
    public void setTitular(String titular) {

        if (titular == null || titular.trim().isEmpty()) {

            System.out.println("Erro: O titular não pode ser vazio.");

        } else {

            this.titular = titular;

        }

    }

    // SET NUMERO CONTA
    public void setNumeroConta(int numeroConta) {

        if (numeroConta <= 0) {

            System.out.println("Erro: O número da conta deve ser maior que zero.");

        } else {

            this.numeroConta = numeroConta;

        }

    }

    // GET TITULAR
    public String getTitular() {
        return this.titular;
    }

    // GET NUMERO CONTA
    public int getNumeroConta() {
        return this.numeroConta;
    }

    // GET SALDO
    public double getSaldo() {
        return this.saldo;
    }

    // DEPOSITAR
    public void depositar(double valor) {

        if (!Double.isFinite(valor) || valor <= 0) {

            System.out.println("Erro: O valor do depósito deve ser positivo e finito.");

        } else {

            this.saldo += valor;

            System.out.println("Depósito realizado com sucesso!");

        }

    }

    // SACAR
    public void sacar(double valor) {

        if (!Double.isFinite(valor) || valor <= 0) {

            System.out.println("Erro: O valor do saque deve ser positivo e finito.");

        } else if (valor > this.saldo) {

            System.out.println("Erro: Saldo insuficiente.");

        } else {

            this.saldo -= valor;

            System.out.println("Saque realizado com sucesso!");

        }

    }

    // EXIBIR DADOS
    public void exibirDados() {

        System.out.println("Titular: " + this.titular);

        System.out.println("Número da conta: " + this.numeroConta);

        System.out.printf("Saldo: R$ %.2f%n", this.saldo);

    }

    // TRANSFERIR - DESAFIO EXTRA
    public void transferir(ContaBancaria destino, double valor) {

        if (destino == null) {

            System.out.println("Erro: A conta de destino não existe.");

        } else if (!Double.isFinite(valor) || valor <= 0) {

            System.out.println("Erro: O valor da transferência deve ser positivo e finito.");

        } else if (valor > this.saldo) {

            System.out.println("Erro: Saldo insuficiente para transferência.");

        } else {

            this.saldo -= valor;

            destino.saldo += valor;

            System.out.println("Transferência realizada com sucesso!");

        }

    }

}

