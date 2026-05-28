package associacao;

public class Aluno extends Pessoa{
    private String matricula;
    private Curso curso; // Associacao Aluno tem um curso
    
    public Aluno(String nome, int idade, String matricula, Curso curso) {
        super(nome, idade); // Chamada da superclasse
        this.matricula = matricula;
        this.curso = curso;
    }
        
    public void exibirAluno() {
        exibirDados(); // Método herdado
        System.out.println("Matricula: "+ matricula);
        curso.exibirCurso(); // Uso da associação
    }
    
 }
    
