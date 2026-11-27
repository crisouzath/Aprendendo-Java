package Exercicios45;

public class Exercicio44 {
    public static void main(String[] args) {
        boolean emailCorreto = true;
        boolean senhaCorreta = true;
        boolean contaAtiva = false;

        if (!contaAtiva) {
            System.out.println("Conta bloqueada");
        } else if (emailCorreto && senhaCorreta) {
            System.out.println("Login realizado");
        } else {
            System.out.println("Dados inválidos");
        }
    }
}
