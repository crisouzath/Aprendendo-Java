package ProjetoRPG.dominio;

import java.util.Scanner;

public class Jogo {

    public String titulo = "A Jornada de Eldoria";
    public Heroi heroi;
    public boolean emExecucao;
    public Fase[] fases;
    public int indiceFaseAtual;

    private final Loja loja = new Loja();
    private final Batalha batalha = new Batalha();
    private final ImpressoraRPG impressora = new ImpressoraRPG();

    private final Pocao pocaoPequena =
            new Pocao("Poção Pequena", 20, 10);

    private final Pocao pocaoGrande =
            new Pocao("Poção Grande", 50, 20);

    private final Arma espadaMadeira =
            new Arma("Espada de Madeira", 2, 15);

    private final Arma espadaFerro =
            new Arma("Espada de Ferro", 8, 40);

    public void configurar(Heroi heroi, Fase[] fases) {
        this.heroi = heroi;
        this.fases = fases;
        this.indiceFaseAtual = 0;
        this.emExecucao = true;
    }

    public void exibirBoasVindas() {
        System.out.println("\n================================");
        System.out.println("       RPG - ELDORIA");
        System.out.println("================================");

        System.out.println("Bem-vindo, " + heroi.nome + "!");
        System.out.println(
                "O Reino de Eldoria está sendo ameaçado por criaturas."
        );

        System.out.println(
                "Atravesse a floresta e a caverna e derrote o Guardião Sombrio."
        );
    }

    public void exibirMenu() {
        System.out.println("\n================================");
        System.out.println("       RPG - ELDORIA");
        System.out.println("================================");

        System.out.println("1 - Ver status do herói");
        System.out.println("2 - Explorar / Lutar");
        System.out.println("3 - Abrir inventário");
        System.out.println("4 - Visitar loja");
        System.out.println("5 - Sair do jogo");
    }

    public int lerOpcao(Scanner scanner) {
        try {
            System.out.print("Escolha uma opção: ");

            return Integer.parseInt(
                    scanner.nextLine().trim()
            );

        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Digite um número.");
            return -1;
        }
    }

    public void executarOpcao(int opcao, Scanner scanner) {
        switch (opcao) {
            case 1:
                impressora.imprimirHeroi(heroi);
                break;

            case 2:
                explorar();
                break;

            case 3:
                impressora.imprimirInventario(heroi);
                break;

            case 4:
                menuLoja();
                break;

            case 5:
                emExecucao = false;
                System.out.println("Até a próxima, herói!");
                break;

            default:
                System.out.println("Opção inexistente. Tente novamente.");
        }
    }

    public void iniciar(Scanner scanner) {
        exibirBoasVindas();

        while (emExecucao &&
                heroi.estaVivo() &&
                indiceFaseAtual < fases.length) {

            exibirMenu();

            int opcao = lerOpcao(scanner);

            executarOpcao(opcao, scanner);
        }

        if (!heroi.estaVivo()) {
            System.out.println("\n================================");
            System.out.println("             GAME OVER");
            System.out.println("================================");
            System.out.println("Seu herói foi derrotado.");
            System.out.println("Sua jornada terminou...");
        }
    }

    private void explorar() {
        if (indiceFaseAtual >= fases.length) {
            return;
        }

        Fase fase = fases[indiceFaseAtual];

        if (fase.concluida) {
            avancarFase();
            return;
        }

        System.out.println("\nVocê entrou em: " + fase.nome);

        boolean venceu = batalha.iniciarBatalha(
                heroi,
                fase.inimigo,
                pocaoPequena,
                new Scanner(System.in)
        );

        if (venceu) {
            heroi.receberRecompensa(fase.inimigo);
            fase.concluida = true;
            avancarFase();

        } else if (!heroi.estaVivo()) {
            emExecucao = false;
        }
    }

    public void avancarFase() {
        if (indiceFaseAtual < fases.length &&
                fases[indiceFaseAtual].concluida) {

            indiceFaseAtual++;
        }

        if (indiceFaseAtual >= fases.length) {
            emExecucao = false;

            System.out.println("\n=====================================");
            System.out.println("           PARABÉNS, HERÓI!");
            System.out.println("=====================================");
            System.out.println("Você derrotou o Guardião Sombrio!");
            System.out.println("O Reino de Eldoria foi salvo!");
            System.out.println("Obrigado por jogar.");
            System.out.println("=====================================");

        } else {
            System.out.println(
                    "\nPróxima região desbloqueada: " +
                            fases[indiceFaseAtual].nome
            );
        }
    }

    private void menuLoja() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("\n=== LOJA ===");
            System.out.println("Ouro: " + heroi.ouro);

            System.out.println("1 - Poção Pequena - 10 ouro");
            System.out.println("2 - Poção Grande - 20 ouro");
            System.out.println("3 - Espada de Madeira - 15 ouro");
            System.out.println("4 - Espada de Ferro - 40 ouro");
            System.out.println("0 - Voltar");

            int opcao = lerOpcao(new Scanner(System.in));

            switch (opcao) {
                case 1:
                    mostrarCompra(
                            loja.comprarPocao(heroi, pocaoPequena),
                            "Poção Pequena"
                    );
                    break;

                case 2:
                    mostrarCompra(
                            loja.comprarPocao(heroi, pocaoGrande),
                            "Poção Grande"
                    );
                    break;

                case 3:
                    mostrarCompra(
                            loja.comprarArma(heroi, espadaMadeira),
                            "Espada de Madeira"
                    );
                    break;

                case 4:
                    mostrarCompra(
                            loja.comprarArma(heroi, espadaFerro),
                            "Espada de Ferro"
                    );
                    break;

                case 0:
                    voltar = true;
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void mostrarCompra(boolean sucesso, String item) {
        if (sucesso) {
            System.out.println(item + " comprado/equipado com sucesso!");
        } else {
            System.out.println(
                    "Compra não realizada. Verifique seu ouro e o preço."
            );
        }
    }
}

