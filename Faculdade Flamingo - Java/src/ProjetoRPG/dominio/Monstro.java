package ProjetoRPG.dominio;

public class Monstro {
    public String nome;
    public int vida;
    public int ataque;
    public int defesa;
    public int ouroRecompensa;
    public int experienciaRecompensa;
    public boolean recompensaRecebida;

    public boolean estaVivo() {
        return vida > 0;
    }

    public int calcularDano(int defesaHeroi) {
        return Math.max(1, ataque - Math.max(0, defesaHeroi));
    }

    public void receberDano(int dano) {
        if (dano > 0) {
            vida = Math.max(0, vida - dano);
        }
    }

    public String gerarResumo() {
        return String.format(
                "%s | Vida: %d | Ataque: %d | Defesa: %d",
                nome, vida, ataque, defesa
        );
    }
}

