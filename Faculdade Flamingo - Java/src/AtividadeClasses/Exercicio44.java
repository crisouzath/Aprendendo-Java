package AtividadeClasses;

public class Exercicio44 {

    static class Aluno {
        String nome;
        double nota1;
        double nota2;

        public double calcularMedia() {
            return (nota1 + nota2) / 2;
        }
    }

    static class ComparadorAluno {
        public Aluno retornarAlunoComMaiorMedia(Aluno aluno1, Aluno aluno2) {
            if (aluno1.calcularMedia() > aluno2.calcularMedia()) {
                return aluno1;
            } else {
                return aluno2;
            }
        }
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        aluno1.nome = "João";
        aluno1.nota1 = 8;
        aluno1.nota2 = 9;

        aluno2.nome = "Maria";
        aluno2.nota1 = 7;
        aluno2.nota2 = 6;

        ComparadorAluno comparador = new ComparadorAluno();

        Aluno melhorAluno = comparador.retornarAlunoComMaiorMedia(aluno1, aluno2);

        System.out.println("Aluno com maior média: " + melhorAluno.nome);
        System.out.println("Média: " + melhorAluno.calcularMedia());
    }
}