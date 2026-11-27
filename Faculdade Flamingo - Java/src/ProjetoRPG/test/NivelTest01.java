package ProjetoRPG.test;

import ProjetoRPG.dominio.Heroi;

/** Teste dos métodos relacionados à progressão do herói. */
public class NivelTest01 {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE NÍVEL E EXPERIÊNCIA ===");

        Heroi heroi = new Heroi();

        System.out.println("Herói criado: " + (heroi != null));
        System.out.println("Nível inicial: " + heroi.nivel);
        System.out.println("Experiência inicial: " + heroi.experiencia);

        heroi.verificarSubidaDeNivel();

        System.out.println("Nível após verificar experiência: " + heroi.nivel);
        System.out.println("Experiência após verificação: " + heroi.experiencia);
    }
}
