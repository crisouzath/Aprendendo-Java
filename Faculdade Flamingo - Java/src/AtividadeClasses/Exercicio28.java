package AtividadeClasses;

public class Exercicio28 {

    static class Funcionario {
        String nome;
        double salario;

        public double calcularBonus(double porcentagemBonus) {
            return salario * porcentagemBonus / 100;
        }
    }

    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.nome = "Carlos";
        funcionario.salario = 3000;

        System.out.println("Bônus: R$ " + funcionario.calcularBonus(10));
    }
}