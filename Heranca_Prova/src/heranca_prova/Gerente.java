package heranca_prova;

public class Gerente extends Funcionario {
    private final String departamento;

    Gerente(String nome, String cpf, String cargo, double salario, String departamento) {
        super(nome, cpf, cargo, salario);
        this.departamento = departamento;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Gerente: " + this.nome);
    }

    public void mostrarDepartamento() {
        System.out.println("Departamento: " + this.departamento);
    }
}