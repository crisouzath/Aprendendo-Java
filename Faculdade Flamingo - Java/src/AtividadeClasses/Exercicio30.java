package AtividadeClasses;

public class Exercicio30 {

    static class Produto {
        String nome;
        int quantidade;

        public boolean estoqueBaixo(int quantidadeMinima) {
            return quantidade < quantidadeMinima;
        }
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Mouse";
        produto.quantidade = 5;

        System.out.println("Estoque baixo: " + produto.estoqueBaixo(10));
    }
}