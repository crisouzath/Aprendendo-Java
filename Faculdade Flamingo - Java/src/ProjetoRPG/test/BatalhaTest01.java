package ProjetoRPG.test;

import ProjetoRPG.dominio.Heroi;
import ProjetoRPG.dominio.Monstro;

/** Teste básico de preparação de uma batalha. */
public class BatalhaTest01 {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE BATALHA ===");

        Heroi heroi = new Heroi();
        Monstro monstro = new Monstro();

        System.out.println("Herói preparado: " + (heroi != null));
        System.out.println("Monstro preparado: " + (monstro != null));

        System.out.println("Herói vivo: " + heroi.estaVivo());
        System.out.println("Monstro vivo: " + monstro.estaVivo());
    }
}
