package AtividadeClasses;

public class Exercicio27 {

    static class Produto {
        String nome;
        double preco;

        public double calcularFrete(double taxaFrete) {
            return preco + taxaFrete;
        }
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Teclado";
        produto.preco = 150;

        System.out.println("Valor final: R$ " + produto.calcularFrete(20));
    }
}