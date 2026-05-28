package agregacao;
import java.util.List;

public class Departamento {
    private String nome;
    private List<Professor> professores;
    
    
    public Departamento(String nome, List<Professor> professores) {
        this.nome = nome;
        this.professores = professores;
    }
    
    
    public void listarProfessores() {
            System.out.print("Agregação: No departamento " + nome +" trabalham :");
            for (Professor p: professores) {
                System.out.print(p.getNome() + " ");
                //Kevin Mitnick
            }
            System.out.println();
    }
}