package AtividadeClasses;

public class Exercicio23 {

    static class Carro {
        String modelo;
        int velocidadeAtual;

        public boolean isMultado(int limiteDaVia) {
            return velocidadeAtual > limiteDaVia;
        }
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.modelo = "Gol";
        carro1.velocidadeAtual = 100;

        carro2.modelo = "Onix";
        carro2.velocidadeAtual = 60;

        System.out.println(carro1.modelo + ": " + carro1.isMultado(80));
        System.out.println(carro2.modelo + ": " + carro2.isMultado(80));
    }
}