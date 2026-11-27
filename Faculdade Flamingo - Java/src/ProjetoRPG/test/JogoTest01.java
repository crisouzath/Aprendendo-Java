package ProjetoRPG.test;

import ProjetoRPG.dominio.Heroi;
import ProjetoRPG.dominio.Monstro;

/**
 * Teste inicial de integração do projeto RPG.
 * Execute este arquivo para verificar se as classes principais estão acessíveis.
 */
public class JogoTest01 {
    public static void main(String[] args) {
        System.out.println("=== TESTE INICIAL DO RPG ===");

        Heroi heroi = new Heroi();
        Monstro monstro = new Monstro();

        System.out.println("Classe Heroi carregada: " + (heroi != null));
        System.out.println("Classe Monstro carregada: " + (monstro != null));

        verificarClasse("ProjetoRPG.dominio.Arma");
        verificarClasse("ProjetoRPG.dominio.Pocao");
        verificarClasse("ProjetoRPG.dominio.Inventario");
        verificarClasse("ProjetoRPG.dominio.Fase");
        verificarClasse("ProjetoRPG.dominio.CadastroHeroi");
        verificarClasse("ProjetoRPG.dominio.CadastroMonstro");
        verificarClasse("ProjetoRPG.dominio.ImpressoraRPG");
        verificarClasse("ProjetoRPG.dominio.Loja");
        verificarClasse("ProjetoRPG.dominio.Batalha");
        verificarClasse("ProjetoRPG.dominio.Jogo");

        System.out.println("=== FIM DO TESTE ===");
    }

    private static void verificarClasse(String nomeCompleto) {
        try {
            Class.forName(nomeCompleto);
            System.out.println("[OK] " + nomeCompleto);
        } catch (ClassNotFoundException e) {
            System.out.println("[ERRO] Classe não encontrada: " + nomeCompleto);
        }
    }
}
