package AtividadeClasses;

public class Exercicio25 {

    static class Pessoa {
        String nome;
        int idade;

        public boolean isMaiorDeIdade(int idadeMinima) {
            return idade >= idadeMinima;
        }
    }

    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();

        pessoa.nome = "João";
        pessoa.idade = 22;

        System.out.println("Maior de idade: " + pessoa.isMaiorDeIdade(18));
    }
}