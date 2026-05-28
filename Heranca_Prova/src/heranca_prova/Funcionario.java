package heranca_prova;

public class Funcionario extends Pessoa {
    private final String cargo;
    private final double salario;

    Funcionario(String nome, String cpf, String cargo, double salario) {
        super(nome, cpf);
        this.cargo = cargo;
        this.salario = salario;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Funcionário: " + this.nome);
    }

    public void mostrarCargo() {
        System.out.println("Cargo: " + this.cargo);
    }

    public void mostrarSalario() {
        System.out.println("Salário: R$ " + this.salario);
    }
}