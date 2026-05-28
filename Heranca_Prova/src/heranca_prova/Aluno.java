package heranca_prova;

public class Aluno extends Pessoa {
    private final String matricula;

    Aluno(String nome, String cpf, String matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Aluno: " + this.nome);

    }

    public void mostrarMatricula() {
        System.out.println("Matrícula: " + this.matricula);
    }

}
