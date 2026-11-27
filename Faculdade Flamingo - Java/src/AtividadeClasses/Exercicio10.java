package AtividadeClasses;

public class Exercicio10 {

    static class Aluno {
        String nome;
        double nota1;
        double nota2;
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nome = "Pedro";
        aluno.nota1 = 8;
        aluno.nota2 = 7;

        System.out.println("Nome: " + aluno.nome);
        System.out.println("Nota 1: " + aluno.nota1);
        System.out.println("Nota 2: " + aluno.nota2);
    }
}