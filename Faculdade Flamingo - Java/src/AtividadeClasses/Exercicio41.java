package AtividadeClasses;

public class Exercicio41 {

    static class Estudante {
        String nome;
        int idade;
        char sexo;
    }

    static class CadastroEstudante {
        public void cadastrar(Estudante estudante, String nome, int idade, char sexo) {
            estudante.nome = nome;
            estudante.idade = idade;
            estudante.sexo = sexo;
        }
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

        CadastroEstudante cadastro = new CadastroEstudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

        cadastro.cadastrar(estudante1, "João", 20, 'M');
        cadastro.cadastrar(estudante2, "Maria", 22, 'F');

        impressora.imprime(estudante1);
        impressora.imprime(estudante2);
    }
}