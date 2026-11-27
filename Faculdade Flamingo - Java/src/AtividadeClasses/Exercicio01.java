package AtividadeClasses;

public class Exercicio01 {

    static class Estudante {
        String nome;
        int idade;
        char sexo;
    }

    public static void main(String[] args) {
        Estudante estudante = new Estudante();

        estudante.nome = "João";
        estudante.idade = 20;
        estudante.sexo = 'M';

        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);
    }
}