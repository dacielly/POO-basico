package heranca_prova;

public class Vendedor extends Funcionario {
    private final double comissao;

    Vendedor(String nome, String cpf, String cargo, double salario, double comissao) {
        super(nome, cpf, cargo, salario);
        this.comissao = comissao;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Vendedor: " + this.nome);
    }

    public void mostrarComissao() {
        System.out.println("Comissão: " + this.comissao + "%");
    }
}