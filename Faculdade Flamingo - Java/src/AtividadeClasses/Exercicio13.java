package AtividadeClasses;

public class Exercicio13 {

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

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();
        Aluno aluno3 = new Aluno();

        aluno1.nome = "João";
        aluno1.nota1 = 9;
        aluno1.nota2 = 8;

        aluno2.nome = "Maria";
        aluno2.nota1 = 6;
        aluno2.nota2 = 5;

        aluno3.nome = "Pedro";
        aluno3.nota1 = 3;
        aluno3.nota2 = 4;

        System.out.println(aluno1.nome + ": " + aluno1.getSituacao());
        System.out.println(aluno2.nome + ": " + aluno2.getSituacao());
        System.out.println(aluno3.nome + ": " + aluno3.getSituacao());
    }
}