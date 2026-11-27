package ProjetoRPG.dominio;

public class ImpressoraRPG {

    public void imprimirHeroi(Heroi heroi) {
        if (heroi == null) {
            System.out.println("Herói inexistente.");
            return;
        }

        System.out.println(heroi.gerarResumo());
    }

    public void imprimirMonstro(Monstro monstro) {
        if (monstro == null) {
            System.out.println("Monstro inexistente.");
            return;
        }

        System.out.println(monstro.gerarResumo());
    }

    public void imprimirInventario(Heroi heroi) {
        if (heroi == null) {
            return;
        }

        System.out.println("\n=== INVENTÁRIO DE " + heroi.nome + " ===");

        if (heroi.inventario == null ||
                heroi.inventario.armaEquipada == null) {

            System.out.println("Arma: Nenhuma arma equipada.");

        } else {
            System.out.println(
                    "Arma: " + heroi.inventario.armaEquipada.nome
            );

            System.out.println(
                    "Bônus: +" +
                            heroi.inventario.armaEquipada.bonusAtaque
            );
        }

        int pocoes = heroi.inventario == null
                ? 0
                : heroi.inventario.quantidadePocoes;

        System.out.println("Poções: " + pocoes);
        System.out.println("Ouro: " + heroi.ouro);
    }
}
