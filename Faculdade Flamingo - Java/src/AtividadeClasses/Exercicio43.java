package AtividadeClasses;

public class Exercicio43 {

    static class Produto {
        String nome;
        double preco;
        int quantidade;
    }

    static class CadastroProduto {
        public void cadastrar(Produto produto, String nome, double preco, int quantidade) {
            produto.nome = nome;
            produto.preco = preco;
            produto.quantidade = quantidade;
        }
    }

    static class ImpressoraProduto {
        public void imprime(Produto produto) {
            System.out.println("Nome: " + produto.nome);
            System.out.println("Preço: R$ " + produto.preco);
            System.out.println("Quantidade: " + produto.quantidade);
        }
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        CadastroProduto cadastro = new CadastroProduto();
        ImpressoraProduto impressora = new ImpressoraProduto();

        cadastro.cadastrar(produto1, "Mouse", 50, 10);
        cadastro.cadastrar(produto2, "Teclado", 100, 5);

        impressora.imprime(produto1);
        impressora.imprime(produto2);
    }
}