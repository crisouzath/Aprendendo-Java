package AtividadeClasses;

public class Exercicio02 {

    static class Professor {
        String nome;
        int idade;
        String disciplina;
        double salario;
    }

    public static void main(String[] args) {
        Professor professor = new Professor();

        professor.nome = "Carlos";
        professor.idade = 35;
        professor.disciplina = "Java";
        professor.salario = 4500;

        System.out.println(professor.nome);
        System.out.println(professor.idade);
        System.out.println(professor.disciplina);
        System.out.println(professor.salario);
    }
}