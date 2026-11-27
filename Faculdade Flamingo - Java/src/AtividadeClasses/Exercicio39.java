package AtividadeClasses;

public class Exercicio39 {

    static class Carro {
        String modelo;
        double velocidadeAtual;

        public void frear(double valor) {
            velocidadeAtual -= valor;

            if (velocidadeAtual < 0) {
                velocidadeAtual = 0;
            }
        }
    }

    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.modelo = "Onix";
        carro.velocidadeAtual = 50;

        carro.frear(60);

        System.out.println("Velocidade final: " + carro.velocidadeAtual);
    }
}