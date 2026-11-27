package AtividadeClasses;

public class Exercicio50 {

    static class Carro {
        String nome;
        String modelo;
        int ano;
        double velocidadeAtual;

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

    static class CadastroCarro {
        public void cadastrar(Carro carro, String nome, String modelo,
                              int ano, double velocidadeAtual) {

            carro.nome = nome;
            carro.modelo = modelo;
            carro.ano = ano;
            carro.velocidadeAtual = velocidadeAtual;
        }
    }

    static class ImpressoraCarro {
        public void imprimir(Carro carro, int limiteDaVia) {
            System.out.println("Nome: " + carro.nome);
            System.out.println("Modelo: " + carro.modelo);
            System.out.println("Ano: " + carro.ano);
            System.out.println("Velocidade atual: " + carro.velocidadeAtual);

            System.out.println(carro.gerarMensagemMulta(limiteDaVia));

            System.out.println("-------------------------");
        }
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        ImpressoraCarro impressora = new ImpressoraCarro();

        cadastro.cadastrar(carro1, "Volkswagen", "Gol", 2020, 100);
        cadastro.cadastrar(carro2, "Fiat", "Uno", 2015, 60);

        impressora.imprimir(carro1, 80);
        impressora.imprimir(carro2, 80);
    }
}