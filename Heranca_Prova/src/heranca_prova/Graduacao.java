package heranca_prova;

public class Graduacao extends Aluno {
    private final String curso;

    Graduacao(String nome, String cpf, String matricula, String curso) {
        super(nome, cpf, matricula);
        this.curso = curso;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Graduando: " + this.nome);
    }

    public void mostrarCurso() {
        System.out.println("Curso: " + this.curso);
    }
}