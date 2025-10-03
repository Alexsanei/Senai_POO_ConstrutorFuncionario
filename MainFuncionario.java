public class MainFuncionario{
    public static void main(String[] args) {
        Funcionario Atendente = new Funcionario("Alan");
        Funcionario Estoquista = new Funcionario("Calebe", 1520.0);

        Atendente.mostrarInfo();
        Estoquista.mostrarInfo();
    }
}