package associacao;
import java.util.ArrayList;
import java.util.List;

public class Pessoa3 {
    // Classe Pessoa (Lado 1 do 1:N)
    private String nome;
    // Uma pessoa tem UMA LISTA de endereços (N)
    private List<Endereco> enderecos;
    
    public Pessoa3(String nome) {
        this.nome =nome;
        this.enderecos = new ArrayList<>();
    }
    
    public void adicionarEndereco(Endereco endereco) {
        this.enderecos.add(endereco);
    } 
    
    public void exibirEnderecos() {
        System.out.println("Endereços de " + nome + ":");
        for (Endereco end : enderecos) {
            System.out.println(" - " + end);
        }
    }
    
}
