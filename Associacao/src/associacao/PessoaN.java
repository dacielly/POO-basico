package associacao;
import java.util.ArrayList;
import java.util.List;

public class PessoaN {
    // Lado N do relacionamento N:N
    private final String nome;
    // Uma pessoa pode ter VÁRIOS endereços
    private final List<EnderecoN> enderecos;

    public PessoaN(String nome) {
        this.nome = nome;
        this.enderecos = new ArrayList<>();
    }

    public void adicionarEndereco(EnderecoN endereco) {
        if (!this.enderecos.contains(endereco)) {
            this.enderecos.add(endereco);
            // Garante a bidirecionalidade
            endereco.adicionarMorador(this);
        }
    }

    public String getNome() {
        return nome;
    }

    public List<EnderecoN> getEnderecos() {
        return enderecos;
    }

    public void exibirEnderecos() {
        System.out.println("Endereços de " + nome + ":");
        for (EnderecoN end : enderecos) {
            System.out.println(" - " + end.getRua() + ", " + end.getCidade());
        }
    }
}