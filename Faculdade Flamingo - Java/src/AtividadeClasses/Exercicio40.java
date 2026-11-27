package AtividadeClasses;

public class Exercicio40 {

    static class Aluno {
        String nome;
        double nota1;
        double nota2;

        public double calcularMedia() {
            return (nota1 + nota2) / 2;
        }

        public void atualizarNotas(double novaNota1, double novaNota2) {
            nota1 = novaNota1;
            nota2 = novaNota2;
        }
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nome = "Pedro";
        aluno.nota1 = 5;
        aluno.nota2 = 6;

        System.out.println("Média antiga: " + aluno.calcularMedia());

        aluno.atualizarNotas(9, 8);

        System.out.println("Nova média: " + aluno.calcularMedia());
    }
}