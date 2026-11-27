package ProjetoRPG.dominio;

public class Fase {
    public String nome;
    public Monstro inimigo;
    public boolean concluida;

    public Fase(String nome, Monstro inimigo) {
        this.nome = nome;
        this.inimigo = inimigo;
        this.concluida = false;
    }
}

