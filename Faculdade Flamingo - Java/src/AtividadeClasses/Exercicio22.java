package AtividadeClasses;

public class Exercicio22 {

    static class Produto {
        String nome;
        double preco;

        public double aumentarPreco(double porcentagem) {
            return preco + (preco * porcentagem / 100);
        }
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Mouse";
        produto.preco = 100;

        System.out.println("Novo preço: R$ " + produto.aumentarPreco(20));
    }
}