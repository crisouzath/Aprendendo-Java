package AtividadeClasses;

public class Exercicio29 {

    static class Termometro {
        double temperaturaAtual;

        public boolean passouDoLimite(double temperaturaLimite) {
            return temperaturaAtual > temperaturaLimite;
        }
    }

    public static void main(String[] args) {
        Termometro termometro = new Termometro();

        termometro.temperaturaAtual = 38;

        System.out.println("Passou do limite: " + termometro.passouDoLimite(37));
    }
}