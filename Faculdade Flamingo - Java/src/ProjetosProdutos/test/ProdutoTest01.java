package ProjetosProdutos.test;

import ProjetosProdutos.dominio.Produto;

public class ProdutoTest01 {

    public static void main(String[] args) {

        // Criando o primeiro produto
        Produto produto01 = new Produto();

        produto01.setNome("Teclado");
        produto01.setPreco(150.00);
        produto01.setQuantidade(5);

        // Criando o segundo produto
        Produto produto02 = new Produto();

        produto02.setNome("Mouse");
        produto02.setPreco(80.00);
        produto02.setQuantidade(10);

        // Exibindo os dados do Produto 01
        System.out.println("========== PRODUTO 01 ==========");
        System.out.println("Nome: " + produto01.getNome());
        System.out.println("Preço: R$ " + produto01.getPreco());
        System.out.println("Quantidade: " + produto01.getQuantidade());
        System.out.println(
                "Valor do estoque: R$ " + produto01.calcularValorEstoque()
        );

        // Exibindo os dados do Produto 02
        System.out.println("\n========== PRODUTO 02 ==========");
        System.out.println("Nome: " + produto02.getNome());
        System.out.println("Preço: R$ " + produto02.getPreco());
        System.out.println("Quantidade: " + produto02.getQuantidade());
        System.out.println(
                "Valor do estoque: R$ " + produto02.calcularValorEstoque()
        );

        // Testando as validações
        System.out.println("\n========== TESTANDO VALIDAÇÕES ==========");

        produto01.setPreco(-500);
        produto02.setQuantidade(-10);

        // Testando o desafio extra
        System.out.println("\n========== ADICIONANDO ESTOQUE ==========");

        produto01.adicionarEstoque(3);

        System.out.println(
                "Nova quantidade do Teclado: " + produto01.getQuantidade()
        );

        System.out.println(
                "Novo valor do estoque: R$ " + produto01.calcularValorEstoque()
        );
    }
}

