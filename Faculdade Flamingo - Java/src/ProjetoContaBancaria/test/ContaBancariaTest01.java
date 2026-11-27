package ProjetoContaBancaria.test;

import ProjetoContaBancaria.dominio.ContaBancaria;

public class ContaBancariaTest01 {

    public static void main(String[] args) {

        // CRIANDO CONTA 01
        ContaBancaria conta01 = new ContaBancaria();

        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);

        // CRIANDO CONTA 02
        ContaBancaria conta02 = new ContaBancaria();

        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);

        // OPERAÇÕES DA CONTA 01
        conta01.depositar(1000);

        conta01.sacar(350);

        // OPERAÇÕES DA CONTA 02
        conta02.depositar(500);

        // EXIBINDO CONTA 01
        System.out.println();
        System.out.println("========== CONTA 01 ==========");

        conta01.exibirDados();

        // EXIBINDO CONTA 02
        System.out.println();
        System.out.println("========== CONTA 02 ==========");

        conta02.exibirDados();

        // TESTANDO VALIDACOES
        System.out.println();
        System.out.println("========== TESTANDO VALIDACOES ==========");

        conta01.depositar(-100);

        conta01.sacar(5000);

        conta02.depositar(0);

        conta02.sacar(-50);

        // DESAFIO EXTRA - TRANSFERENCIA
        System.out.println();
        System.out.println("========== TRANSFERENCIA ==========");

        conta01.transferir(conta02, 150);

        // EXIBINDO SALDOS ATUALIZADOS
        System.out.println();
        System.out.println("========== SALDOS APOS TRANSFERENCIA ==========");

        System.out.println(
                "Rafael: R$ " + conta01.getSaldo()
        );

        System.out.println(
                "Ana: R$ " + conta02.getSaldo()
        );

    }

}
