package AtividadeClasses;

public class Exercicio33 {

    static class Produto {
        String nome;
        double preco;
        int quantidade;

        public double calcularValorTotal() {
            return preco * quantidade;
        }
    }

    static class ImpressoraProduto {
        public void imprime(Produto produto) {
            System.out.println("Nome: " + produto.nome);
            System.out.println("Preço: R$ " + produto.preco);
            System.out.println("Quantidade: " + produto.quantidade);
            System.out.println("Valor total: R$ " + produto.calcularValorTotal());
        }
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.nome = "Mouse";
        produto1.preco = 50;
        produto1.quantidade = 10;

        produto2.nome = "Teclado";
        produto2.preco = 100;
        produto2.quantidade = 5;

        ImpressoraProduto impressora = new ImpressoraProduto();

        impressora.imprime(produto1);
        impressora.imprime(produto2);
    }
}