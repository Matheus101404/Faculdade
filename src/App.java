public class App {
    public static void main(String[] args) throws Exception {
        Funcionario joao = new Funcionario("João", 2000.0);
        Gerente maria = new Gerente("Maria", 4000.0, 1500.0);
        Desenvolvedor carlos = new Desenvolvedor("Carlos", 3000.0, 10.0, 50.0);

        joao.exibirInformacoes();
        maria.calculoSalario();
        maria.exibirInformacoes();
        carlos.calculoHoraExtra();
        carlos.exibirInformacoes();

    }
}
