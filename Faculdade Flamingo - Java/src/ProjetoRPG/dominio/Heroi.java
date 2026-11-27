package ProjetoRPG.dominio;

public class Heroi {
    public String nome;
    public int vida;
    public int vidaMaxima;
    public int ataque;
    public int defesa;
    public int nivel;
    public int experiencia;
    public int ouro;
    public Inventario inventario;

    public Heroi() {
        inventario = new Inventario();
        nivel = 1;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public int calcularAtaqueTotal() {
        int bonus = 0;

        if (inventario != null && inventario.armaEquipada != null) {
            bonus = inventario.armaEquipada.bonusAtaque;
        }

        return ataque + bonus;
    }

    public int calcularDano(int defesaInimigo) {
        return Math.max(1, calcularAtaqueTotal() - Math.max(0, defesaInimigo));
    }

    public void receberDano(int dano) {
        if (dano > 0) {
            vida = Math.max(0, vida - dano);
        }
    }

    public void curar(int pontosDeCura) {
        if (pontosDeCura > 0) {
            vida = Math.min(vidaMaxima, vida + pontosDeCura);
        }
    }

    public String gerarResumo() {
        return String.format(
                "%s | Vida: %d/%d | Ataque: %d | Defesa: %d | Nível: %d | XP: %d | Ouro: %d",
                nome, vida, vidaMaxima, calcularAtaqueTotal(),
                defesa, nivel, experiencia, ouro
        );
    }

    public boolean usarPocao(Pocao pocao) {
        if (pocao == null || inventario == null ||
                inventario.quantidadePocoes <= 0 ||
                !estaVivo() || vida >= vidaMaxima ||
                pocao.pontosCura <= 0) {
            return false;
        }

        curar(pocao.pontosCura);
        inventario.quantidadePocoes--;

        System.out.println(nome + " usou " + pocao.nome + ".");

        return true;
    }

    public void receberRecompensa(Monstro monstro) {
        if (monstro == null || monstro.recompensaRecebida) {
            return;
        }

        ouro += Math.max(0, monstro.ouroRecompensa);
        experiencia += Math.max(0, monstro.experienciaRecompensa);

        monstro.recompensaRecebida = true;

        System.out.println("Recompensa recebida!");
        System.out.println("Ouro: +" + monstro.ouroRecompensa);
        System.out.println("Experiência: +" + monstro.experienciaRecompensa);

        verificarSubidaDeNivel();
    }

    public void verificarSubidaDeNivel() {
        while (experiencia >= nivel * 100) {
            experiencia -= nivel * 100;

            nivel++;
            ataque += 3;
            vidaMaxima += 10;
            vida = vidaMaxima;

            System.out.println("Você subiu para o nível " + nivel + "!");
        }
    }
}

