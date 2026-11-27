package AtividadeClasses;

public class Exercicio32 {

    static class Carro {
        String nome;
        String modelo;
        int ano;
        double velocidadeAtual;
    }

    static class ImpressoraCarro {
        public void imprime(Carro carro) {
            System.out.println("Nome: " + carro.nome);
            System.out.println("Modelo: " + carro.modelo);
            System.out.println("Ano: " + carro.ano);
            System.out.println("Velocidade: " + carro.velocidadeAtual);
        }
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Volkswagen";
        carro1.modelo = "Gol";
        carro1.ano = 2020;
        carro1.velocidadeAtual = 80;

        carro2.nome = "Fiat";
        carro2.modelo = "Uno";
        carro2.ano = 2015;
        carro2.velocidadeAtual = 60;

        ImpressoraCarro impressora = new ImpressoraCarro();

        impressora.imprime(carro1);
        impressora.imprime(carro2);
    }
}