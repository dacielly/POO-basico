package heranca;


public class Aluno extends Pessoa {
    String matricula;
    
    Aluno(String nome, int idade, String matricula) {
        super(nome, idade); // chama o construtor da classe pai
        this.matricula = matricula;
    }
    
    @Override
    public void Mostrar() {
        System.out.println("Matricula: "+ this.matricula);
        System.out.println("Nome: "+ this.nome);
        System.out.println("Idade: "+ this.idade + "\n");
    }
    
}
