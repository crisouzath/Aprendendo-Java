package ProjetoRPG.test;

import ProjetoRPG.dominio.Arma;
import ProjetoRPG.dominio.Heroi;
import ProjetoRPG.dominio.Inventario;
import ProjetoRPG.dominio.Monstro;
import ProjetoRPG.dominio.Pocao;

/** Teste básico de criação e referência entre objetos do domínio. */
public class ReferenciaTest01 {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE REFERÊNCIAS ===");

        Heroi heroi = new Heroi();
        Monstro monstro = new Monstro();
        Arma arma = new Arma("Espada de Ferro", 5, 40);
        Pocao pocao = new Pocao("Poção de Vida", 30, 20);

        Inventario inventario = heroi.inventario;

        System.out.println("Herói criado: " + (heroi != null));
        System.out.println("Monstro criado: " + (monstro != null));
        System.out.println("Arma criada: " + (arma != null));
        System.out.println("Poção criada: " + (pocao != null));
        System.out.println("Inventário associado ao herói: " + (inventario != null));
    }
}
