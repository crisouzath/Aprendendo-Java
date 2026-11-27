package AtividadeClasses;

public class Exercicio48 {

    static class Produto {
        String nome;
        double preco;
    }

    static class Promocao {
        public void aplicarDesconto(Produto produto, double porcentagem) {
            produto.preco = produto.preco - (produto.preco * porcentagem / 100);
        }
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Notebook";
        produto.preco = 4000;

        System.out.println("Preço antes: R$ " + produto.preco);

        Promocao promocao = new Promocao();

        promocao.aplicarDesconto(produto, 10);

        System.out.println("Preço depois: R$ " + produto.preco);
    }
}