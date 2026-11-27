package ProjetoRPG.test;

import ProjetoRPG.dominio.Heroi;
import ProjetoRPG.dominio.Pocao;

/** Teste básico de criação e uso de poção. */
public class PocaoTest01 {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE POÇÃO ===");

        Heroi heroi = new Heroi();
        Pocao pocao = new Pocao("Poção de Vida", 30, 20);

        System.out.println("Herói criado: " + (heroi != null));
        System.out.println("Poção criada: " + (pocao != null));

        try {
            heroi.usarPocao(pocao);
            System.out.println("Método usarPocao executado.");
        } catch (Exception e) {
            System.out.println("Não foi possível usar a poção: " + e.getMessage());
        }
    }
}
