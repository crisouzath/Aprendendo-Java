package AtividadeClasses;

public class Exercicio14 {

    static class Produto {
        String nome;
        double preco;
        int quantidade;

        public double calcularValorTotal() {
            return preco * quantidade;
        }
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Mouse";
        produto.preco = 50;
        produto.quantidade = 10;

        System.out.println("Valor total: R$ " + produto.calcularValorTotal());
    }
}