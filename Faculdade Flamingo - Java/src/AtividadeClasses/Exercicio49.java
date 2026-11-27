package AtividadeClasses;

public class Exercicio49 {

    static class Aluno {
        String nome;
        double nota1;
        double nota2;

        public double calcularMedia() {
            return (nota1 + nota2) / 2;
        }

        public String getSituacao() {
            if (calcularMedia() >= 7) {
                return "Aprovado";
            } else if (calcularMedia() >= 5) {
                return "Recuperação";
            } else {
                return "Reprovado";
            }
        }
    }

    static class Secretaria {
        public void atualizarAluno(Aluno aluno, double nota1, double nota2) {
            aluno.nota1 = nota1;
            aluno.nota2 = nota2;
        }
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nome = "Pedro";
        aluno.nota1 = 4;
        aluno.nota2 = 5;

        System.out.println("Situação antiga: " + aluno.getSituacao());

        Secretaria secretaria = new Secretaria();

        secretaria.atualizarAluno(aluno, 8, 9);

        System.out.println("Nova situação: " + aluno.getSituacao());
    }
}