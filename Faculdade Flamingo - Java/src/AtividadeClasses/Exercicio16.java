package AtividadeClasses;

public class Exercicio16 {

    static class Carro {
        String modelo;
        int ano;

        public String verificarIdadeDoCarro() {
            if (ano < 2010) {
                return "Carro antigo";
            } else {
                return "Carro novo";
            }
        }
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.modelo = "Gol";
        carro1.ano = 2005;

        carro2.modelo = "Onix";
        carro2.ano = 2022;

        System.out.println(carro1.modelo + ": " + carro1.verificarIdadeDoCarro());
        System.out.println(carro2.modelo + ": " + carro2.verificarIdadeDoCarro());
    }
}