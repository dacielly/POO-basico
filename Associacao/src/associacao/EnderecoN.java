package associacao;
import java.util.ArrayList;
import java.util.List;

public class EnderecoN {
    private final String rua;
    private final String cidade;
    // Lista de pessoas que vivem neste endreço (N:N)
    private final List<PessoaN> moradores;
    
    public EnderecoN(String rua, String cidade) {
        this.rua = rua;
        this.cidade = cidade;
        this.moradores = new ArrayList<>();
    }
    
    public void adicionarMorador(PessoaN pessoa) {
        if (!this.moradores.contains(pessoa)) {
            this.moradores.add(pessoa);
            // Garante a bidirecionalidade
            pessoa.adicionarEndereco(this);
        }
    }
    
    public String getRua() {
        return rua;
    }
    
    public String getCidade() {
        return cidade;
    }
    
    public List<PessoaN> getMoradores() {
        return moradores;
    }
    
}
