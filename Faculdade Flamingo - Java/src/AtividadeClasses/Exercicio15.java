package AtividadeClasses;

public class Exercicio15 {

    static class Produto {
        String nome;
        double preco;

        public String verificarCategoria() {
            if (preco >= 1000) {
                return "Produto caro";
            } else {
                return "Produto barato";
            }
        }
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.nome = "Notebook";
        produto1.preco = 3500;

        produto2.nome = "Mouse";
        produto2.preco = 80;

        System.out.println(produto1.nome + ": " + produto1.verificarCategoria());
        System.out.println(produto2.nome + ": " + produto2.verificarCategoria());
    }
}