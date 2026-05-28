package heranca_prova;

public class Pessoa {
    protected final String nome;
    private final String cpf;

    Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
    void mostrarNome() {
        System.out.println("Pessoa: "+this.nome);
    }
    void mostrarCpf() {
        System.out.println("CPF: "+this.cpf);
    }
}