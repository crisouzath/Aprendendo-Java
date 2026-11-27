package AtividadeClasses;

public class Exercicio42 {

    static class Carro {
        String nome;
        String modelo;
        int ano;
        double velocidadeAtual;
    }

    static class CadastroCarro {
        public void cadastrar(Carro carro, String nome, String modelo, int ano, double velocidadeAtual) {
            carro.nome = nome;
            carro.modelo = modelo;
            carro.ano = ano;
            carro.velocidadeAtual = velocidadeAtual;
        }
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

        CadastroCarro cadastro = new CadastroCarro();
        ImpressoraCarro impressora = new ImpressoraCarro();

        cadastro.cadastrar(carro1, "Volkswagen", "Gol", 2020, 80);
        cadastro.cadastrar(carro2, "Fiat", "Uno", 2015, 60);

        impressora.imprime(carro1);
        impressora.imprime(carro2);
    }
}