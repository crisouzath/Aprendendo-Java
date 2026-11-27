package AtividadeClasses;

public class Exercicio08 {

    static class Animal {
        String nome;
        String especie;
        int idade;
    }

    public static void main(String[] args) {
        Animal animal1 = new Animal();
        Animal animal2 = new Animal();

        animal1.nome = "Rex";
        animal1.especie = "Cachorro";
        animal1.idade = 5;

        animal2.nome = "Mimi";
        animal2.especie = "Gato";
        animal2.idade = 3;

        System.out.println(animal1.nome + " - " + animal1.especie + " - " + animal1.idade);
        System.out.println(animal2.nome + " - " + animal2.especie + " - " + animal2.idade);
    }
}