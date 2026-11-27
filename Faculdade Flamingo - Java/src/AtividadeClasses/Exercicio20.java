package AtividadeClasses;

public class Exercicio20 {

    static class Celular {
        String modelo;
        double preco;

        public boolean isPremium() {
            return preco >= 4000;
        }
    }

    public static void main(String[] args) {
        Celular celular1 = new Celular();
        Celular celular2 = new Celular();

        celular1.modelo = "Samsung S25";
        celular1.preco = 4500;

        celular2.modelo = "Samsung A15";
        celular2.preco = 1200;

        System.out.println(celular1.modelo + ": " + celular1.isPremium());
        System.out.println(celular2.modelo + ": " + celular2.isPremium());
    }
}