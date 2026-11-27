package AtividadeClasses;

public class Exercicio09 {

    static class Filme {
        String titulo;
        String genero;
        int duracaoMinutos;
        int classificacaoIndicativa;
    }

    public static void main(String[] args) {
        Filme filme = new Filme();

        filme.titulo = "Vingadores";
        filme.genero = "Ação";
        filme.duracaoMinutos = 180;
        filme.classificacaoIndicativa = 12;

        System.out.println("Título: " + filme.titulo);
        System.out.println("Gênero: " + filme.genero);
        System.out.println("Duração: " + filme.duracaoMinutos + " minutos");
        System.out.println("Classificação: " + filme.classificacaoIndicativa);
    }
}