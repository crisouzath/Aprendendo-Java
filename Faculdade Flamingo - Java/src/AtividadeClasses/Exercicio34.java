package AtividadeClasses;

public class Exercicio34 {

    static class Aluno {
        String nome;
        double nota1;
        double nota2;

        public double calcularMedia() {
            return (nota1 + nota2) / 2;
        }

        public void imprimirSituacao() {
            if (calcularMedia() >= 7) {
                System.out.println("Aprovado");
            } else if (calcularMedia() >= 5) {
                System.out.println("Recuperação");
            } else {
                System.out.println("Reprovado");
            }
        }
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nome = "Pedro";
        aluno.nota1 = 8;
        aluno.nota2 = 7;

        aluno.imprimirSituacao();
    }
}