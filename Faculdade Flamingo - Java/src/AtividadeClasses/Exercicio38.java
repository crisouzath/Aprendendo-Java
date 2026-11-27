package AtividadeClasses;

public class Exercicio38 {

    static class Carro {
        String modelo;
        double velocidadeAtual;

        public void acelerar(double valor) {
            velocidadeAtual += valor;
        }
    }

    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.modelo = "Gol";
        carro.velocidadeAtual = 40;

        System.out.println("Velocidade antes: " + carro.velocidadeAtual);

        carro.acelerar(30);

        System.out.println("Velocidade depois: " + carro.velocidadeAtual);
    }
}