public class Gerente extends Funcionario {

    double bonus;

    public double calcularSalarioTotal() {
        return salario + bonus;
    }

    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário total: " + calcularSalarioTotal());
    }
}