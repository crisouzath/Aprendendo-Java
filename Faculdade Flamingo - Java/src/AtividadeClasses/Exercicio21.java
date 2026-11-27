package AtividadeClasses;

public class Exercicio21 {

    static class Produto {
        String nome;
        double preco;

        public double aplicarDesconto(double porcentagem) {
            return preco - (preco * porcentagem / 100);
        }
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Notebook";
        produto.preco = 100;

        System.out.println("Preço com desconto: R$ " + produto.aplicarDesconto(10));
    }
}