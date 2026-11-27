package ProjetoRPG.dominio;

import java.util.Scanner;

public class Batalha {

    public void atacarComHeroi(Heroi heroi, Monstro monstro) {
        if (heroi == null || monstro == null ||
                !heroi.estaVivo() || !monstro.estaVivo()) {
            return;
        }

        int dano = heroi.calcularDano(monstro.defesa);

        monstro.receberDano(dano);

        System.out.println(
                heroi.nome + " causou " + dano +
                        " de dano em " + monstro.nome + "."
        );
    }

    public void atacarComMonstro(Monstro monstro, Heroi heroi) {
        if (heroi == null || monstro == null ||
                !heroi.estaVivo() || !monstro.estaVivo()) {
            return;
        }

        int dano = monstro.calcularDano(heroi.defesa);

        heroi.receberDano(dano);

        System.out.println(
                monstro.nome + " causou " + dano +
                        " de dano em " + heroi.nome + "."
        );
    }

    public void executarTurno(Heroi heroi, Monstro monstro) {
        atacarComHeroi(heroi, monstro);

        if (monstro.estaVivo() && heroi.estaVivo()) {
            atacarComMonstro(monstro, heroi);
        }

        System.out.println("Vida do herói: " + heroi.vida);
        System.out.println("Vida do monstro: " + monstro.vida);
    }

    public boolean iniciarBatalha(
            Heroi heroi,
            Monstro monstro,
            Pocao pocao,
            Scanner scanner
    ) {
        if (heroi == null || monstro == null || scanner == null) {
            return false;
        }

        System.out.println("\nUm " + monstro.nome + " apareceu!");

        while (heroi.estaVivo() && monstro.estaVivo()) {

            System.out.println("\n1 - Atacar");
            System.out.println("2 - Usar poção");
            System.out.println("3 - Fugir");

            int opcao = lerOpcao(scanner, 1, 3);

            if (opcao == 3) {
                System.out.println("Você fugiu do combate.");
                return false;
            }

            boolean acaoValida = false;

            if (opcao == 1) {
                atacarComHeroi(heroi, monstro);
                acaoValida = true;

            } else if (opcao == 2) {
                acaoValida = heroi.usarPocao(pocao);

                if (!acaoValida) {
                    System.out.println("Não foi possível usar uma poção.");
                }
            }

            if (acaoValida && monstro.estaVivo() && heroi.estaVivo()) {
                atacarComMonstro(monstro, heroi);
            }

            System.out.println(
                    "Sua vida: " + heroi.vida + "/" + heroi.vidaMaxima
            );

            System.out.println(
                    "Vida de " + monstro.nome + ": " + monstro.vida
            );
        }

        if (heroi.estaVivo() && !monstro.estaVivo()) {
            System.out.println("Você venceu a batalha!");
            return true;
        }

        System.out.println("Você foi derrotado.");
        return false;
    }

    private int lerOpcao(Scanner scanner, int min, int max) {
        while (true) {
            try {
                System.out.print("Escolha: ");

                int valor = Integer.parseInt(
                        scanner.nextLine().trim()
                );

                if (valor >= min && valor <= max) {
                    return valor;
                }

            } catch (NumberFormatException e) {
                // Entrada inválida: solicita novamente.
            }

            System.out.println("Opção inválida. Tente novamente.");
        }
    }
}

