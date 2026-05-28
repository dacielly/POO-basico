package heranca_prova;

public class Tecnico extends Aluno {
    private final String registroProfissional;

    Tecnico(String nome, String cpf, String matricula, String registroProfissional) {
        super(nome, cpf, matricula);
        this.registroProfissional = registroProfissional;
    }

    @Override
    public void mostrarNome() {
        System.out.println("Técnico: " + this.nome);
    }

    public void mostrarCRT() {
        System.out.println("Certificado de Responsabilidade Técnica: " + this.registroProfissional);
    }
}