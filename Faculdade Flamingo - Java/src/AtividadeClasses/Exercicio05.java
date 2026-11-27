package AtividadeClasses;

public class Exercicio05 {

    static class Livro {
        String titulo;
        String autor;
        int numeroPaginas;
        double preco;
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.titulo = "Harry Potter";
        livro1.autor = "J.K. Rowling";
        livro1.numeroPaginas = 350;
        livro1.preco = 50;

        livro2.titulo = "O Hobbit";
        livro2.autor = "J.R.R. Tolkien";
        livro2.numeroPaginas = 300;
        livro2.preco = 45;

        System.out.println(livro1.titulo + " - " + livro1.autor);
        System.out.println(livro1.numeroPaginas + " páginas - R$ " + livro1.preco);

        System.out.println(livro2.titulo + " - " + livro2.autor);
        System.out.println(livro2.numeroPaginas + " páginas - R$ " + livro2.preco);
    }
}