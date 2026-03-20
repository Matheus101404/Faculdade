
public class Desenvolvedor extends Funcionario {
    private double horasExtras;
    private double valorHoraExtra;

    public Desenvolvedor(String nome, double salarioBase, double horasExtras, double valorHoraExtra) {
        super(nome, salarioBase);
        this.horasExtras = horasExtras;
        this.valorHoraExtra = valorHoraExtra;

    }

    public void setHorasExtras(double horasExtras) {
        this.horasExtras = horasExtras;
    }

    public double getHorasExtra() {
        return horasExtras;
    }

    public void setValorHoraExtra(double valorHoraExtra) {
        this.valorHoraExtra = valorHoraExtra;

    }

    public double getValorHoraExtra() {
        return valorHoraExtra;

    }

    public double calculoHoraExtra() {
        this.setSalarioBase(this.getSalarioBase() + horasExtras * valorHoraExtra);
        return this.getSalarioBase();
    }

}
