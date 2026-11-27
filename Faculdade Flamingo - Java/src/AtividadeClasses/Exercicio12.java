package AtividadeClasses;

public class Exercicio12 {

    static class Aluno {
        double nota1;
        double nota2;

        public double calcularMedia() {
            return (nota1 + nota2) / 2;
        }

        public boolean isAprovado() {
            return calcularMedia() >= 7;
        }
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nota1 = 8;
        aluno.nota2 = 9;

        System.out.println("Aprovado: " + aluno.isAprovado());
    }
}