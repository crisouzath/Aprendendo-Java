package AtividadeClasses;

public class Exercicio24 {

    static class Carro {
        String modelo;
        int velocidadeAtual;

        public boolean isMultado(int limiteDaVia) {
            return velocidadeAtual > limiteDaVia;
        }

        public String gerarMensagemMulta(int limiteDaVia) {
            if (isMultado(limiteDaVia)) {
                return "Passou do limite da via";
            } else {
                return "Não passou do limite da via";
            }
        }
    }

    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.modelo = "Gol";
        carro.velocidadeAtual = 100;

        System.out.println(carro.gerarMensagemMulta(80));
    }
}