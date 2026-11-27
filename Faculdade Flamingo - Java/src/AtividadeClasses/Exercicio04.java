package AtividadeClasses;

public class Exercicio04 {

    static class Produto {
        String nome;
        double preco;
        int quantidade;
    }

    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Notebook";
        produto.preco = 3500;
        produto.quantidade = 10;

        System.out.println("Nome: " + produto.nome);
        System.out.println("Preço: " + produto.preco);
        System.out.println("Quantidade: " + produto.quantidade);
    }
}