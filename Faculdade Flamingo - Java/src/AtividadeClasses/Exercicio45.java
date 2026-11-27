package AtividadeClasses;

public class Exercicio45 {

    static class Produto {
        String nome;
        double preco;
    }

    static class ComparadorProduto {
        public Produto retornarProdutoMaisCaro(Produto produto1, Produto produto2) {
            if (produto1.preco > produto2.preco) {
                return produto1;
            } else {
                return produto2;
            }
        }
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.nome = "Notebook";
        produto1.preco = 3500;

        produto2.nome = "Celular";
        produto2.preco = 4500;

        ComparadorProduto comparador = new ComparadorProduto();

        Produto maisCaro = comparador.retornarProdutoMaisCaro(produto1, produto2);

        System.out.println("Produto mais caro: " + maisCaro.nome);
        System.out.println("Preço: R$ " + maisCaro.preco);
    }
}