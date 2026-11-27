package ProjetoRPG.dominio;

public class CadastroHeroi {

    public void cadastrar(
            Heroi heroi,
            String nome,
            int vidaMaxima,
            int ataque,
            int defesa
    ) {
        if (heroi == null) {
            throw new IllegalArgumentException("Herói inválido.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }

        if (vidaMaxima <= 0 || ataque < 0 || defesa < 0) {
            throw new IllegalArgumentException("Atributos inválidos.");
        }

        heroi.nome = nome.trim();
        heroi.vida = vidaMaxima;
        heroi.vidaMaxima = vidaMaxima;
        heroi.ataque = ataque;
        heroi.defesa = defesa;
        heroi.nivel = 1;
        heroi.experiencia = 0;
        heroi.ouro = 30;

        heroi.inventario = new Inventario();
        heroi.inventario.quantidadePocoes = 2;
    }
}

