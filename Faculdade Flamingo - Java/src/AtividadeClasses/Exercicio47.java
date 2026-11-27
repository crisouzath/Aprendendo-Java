package AtividadeClasses;

public class Exercicio47 {

    static class Carro {
        String modelo;
        double velocidadeAtual;
    }

    static class Oficina {
        public void trocarVelocidades(Carro carro1, Carro carro2) {
            double velocidadeTemporaria = carro1.velocidadeAtual;

            carro1.velocidadeAtual = carro2.velocidadeAtual;
            carro2.velocidadeAtual = velocidadeTemporaria;
        }
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.modelo = "Gol";
        carro1.velocidadeAtual = 80;

        carro2.modelo = "Onix";
        carro2.velocidadeAtual = 120;

        System.out.println("Antes da troca:");
        System.out.println(carro1.modelo + ": " + carro1.velocidadeAtual);
        System.out.println(carro2.modelo + ": " + carro2.velocidadeAtual);

        Oficina oficina = new Oficina();

        oficina.trocarVelocidades(carro1, carro2);

        System.out.println("Depois da troca:");
        System.out.println(carro1.modelo + ": " + carro1.velocidadeAtual);
        System.out.println(carro2.modelo + ": " + carro2.velocidadeAtual);
    }
}