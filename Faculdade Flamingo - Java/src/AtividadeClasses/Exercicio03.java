package AtividadeClasses;

public class Exercicio03 {

    static class Carro {
        String nome;
        String modelo;
        int ano;
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Fiat";
        carro1.modelo = "Uno";
        carro1.ano = 2015;

        carro2.nome = "Volkswagen";
        carro2.modelo = "Gol";
        carro2.ano = 2020;

        System.out.println(carro1.nome + " " + carro1.modelo + " " + carro1.ano);
        System.out.println(carro2.nome + " " + carro2.modelo + " " + carro2.ano);
    }
}