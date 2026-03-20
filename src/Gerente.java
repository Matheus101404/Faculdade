public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;

    }

    public double calculoSalario() {
        this.setSalarioBase(this.getSalarioBase() + bonus);
        return this.getSalarioBase();
    }

}
