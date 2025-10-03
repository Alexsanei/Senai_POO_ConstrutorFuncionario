public class Funcionario {
    String nome;
    double salarioBruto;
    double salarioLiquido;

    public Funcionario(String nome, double salarioBruto){
        this.nome = nome;
        this.salarioBruto = salarioBruto;
        this.salarioLiquido = salarioBruto - (salarioBruto * 0.1);
    }

    public Funcionario(String nome){
        this.nome = nome;
        this.salarioBruto = 2000;
        this.salarioLiquido = salarioBruto - (salarioBruto * 0.1);
    }
    public void mostrarInfo(){
        System.err.println("Nome: " + nome
                            + "\nSalario Bruto " + salarioBruto
                            + "\nSalario Liquido: " + salarioLiquido);
    }
}