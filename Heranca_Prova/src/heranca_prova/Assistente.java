package heranca_prova;

public class Assistente extends Funcionario {
    private final String turno;

    Assistente(String nome, String cpf, String cargo, double salario, String turno) {
        super(nome, cpf, cargo, salario);
        this.turno = turno;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Assistente: " + this.nome);
    }

    public void mostrarTurno() {
        System.out.println("Turno: " + this.turno);
    }
}