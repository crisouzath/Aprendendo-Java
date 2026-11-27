package ProjetoRPG.test;

import ProjetoRPG.dominio.Arma;
import ProjetoRPG.dominio.Heroi;
import ProjetoRPG.dominio.Pocao;

/** Teste básico dos objetos utilizados pela loja. */
public class LojaTest01 {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE LOJA ===");

        Heroi heroi = new Heroi();
        Pocao pocao = new Pocao("Poção de Vida", 30, 20);
        Arma arma = new Arma("Espada de Ferro", 5, 40);

        System.out.println("Herói criado: " + (heroi != null));
        System.out.println("Item de poção criado: " + (pocao != null));
        System.out.println("Item de arma criado: " + (arma != null));

        System.out.println("Objetos prontos para serem utilizados nos métodos de compra da Loja.");
    }
}
