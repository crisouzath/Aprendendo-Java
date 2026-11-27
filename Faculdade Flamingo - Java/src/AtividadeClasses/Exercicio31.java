package AtividadeClasses;

public class Exercicio31 {

    static class Estudante {
        String nome;
        int idade;
        char sexo;
    }

    static class ImpressoraEstudante {
        public void imprime(Estudante estudante) {
            System.out.println("Nome: " + estudante.nome);
            System.out.println("Idade: " + estudante.idade);
            System.out.println("Sexo: " + estudante.sexo);
        }
    }

    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        estudante1.nome = "João";
        estudante1.idade = 20;
        estudante1.sexo = 'M';

        estudante2.nome = "Maria";
        estudante2.idade = 22;
        estudante2.sexo = 'F';

        ImpressoraEstudante impressora = new ImpressoraEstudante();

        impressora.imprime(estudante1);
        impressora.imprime(estudante2);
    }
}