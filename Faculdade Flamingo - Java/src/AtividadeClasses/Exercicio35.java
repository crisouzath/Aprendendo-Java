package AtividadeClasses;

public class Exercicio35 {

    static class Carro {
        String modelo;
        int velocidadeAtual;

        public boolean isMultado(int limiteDaVia) {
            return velocidadeAtual > limiteDaVia;
        }

        public void imprimirMulta(int limiteDaVia) {
            if (isMultado(limiteDaVia)) {
                System.out.println("Você tem uma multa para pagar");
            } else {
                System.out.println("Zero multas");
            }
        }
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.modelo = "Gol";
        carro1.velocidadeAtual = 100;

        carro2.modelo = "Onix";
        carro2.velocidadeAtual = 60;

        carro1.imprimirMulta(80);
        carro2.imprimirMulta(80);
    }
}