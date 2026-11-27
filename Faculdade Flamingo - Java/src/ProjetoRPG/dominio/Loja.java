package ProjetoRPG.dominio;

public class Loja {

    public boolean comprarPocao(Heroi heroi, Pocao pocao) {
        if (heroi == null || pocao == null ||
                heroi.inventario == null ||
                pocao.preco <= 0 ||
                pocao.pontosCura <= 0 ||
                heroi.ouro < pocao.preco) {

            return false;
        }

        heroi.ouro -= pocao.preco;
        heroi.inventario.quantidadePocoes++;

        return true;
    }

    public boolean comprarArma(Heroi heroi, Arma arma) {
        if (heroi == null || arma == null ||
                heroi.inventario == null ||
                arma.preco <= 0 ||
                arma.bonusAtaque < 0 ||
                heroi.ouro < arma.preco) {

            return false;
        }

        heroi.ouro -= arma.preco;
        heroi.inventario.armaEquipada = arma;

        return true;
    }
}

