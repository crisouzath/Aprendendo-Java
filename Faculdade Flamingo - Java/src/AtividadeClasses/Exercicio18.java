package AtividadeClasses;

public class Exercicio18 {

    static class Livro {
        String titulo;
        int numeroPaginas;

        public String verificarTamanho() {
            if (numeroPaginas > 300) {
                return "Livro grande";
            } else {
                return "Livro pequeno";
            }
        }
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.titulo = "Livro A";
        livro1.numeroPaginas = 500;

        livro2.titulo = "Livro B";
        livro2.numeroPaginas = 200;

        System.out.println(livro1.titulo + ": " + livro1.verificarTamanho());
        System.out.println(livro2.titulo + ": " + livro2.verificarTamanho());
    }
}