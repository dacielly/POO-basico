package agregacao;

public class Medico {
    private String nome;
    
    
    public Medico(String nome) {
        this.nome = nome;
    }
    
    public void realizarConsulta(Paciente paciente) {
        System.out.println("Associação: "+ this.nome +
                " está entendendo "+ paciente.getNome());
    }
    
}