package AtividadeClasses;

public class Exercicio19 {

    static class Filme {
        String titulo;
        int duracaoMinutos;

        public boolean isFilmeLongo() {
            return duracaoMinutos > 120;
        }
    }

    public static void main(String[] args) {
        Filme filme = new Filme();

        filme.titulo = "Vingadores";
        filme.duracaoMinutos = 180;

        System.out.println("Filme longo: " + filme.isFilmeLongo());
    }
}