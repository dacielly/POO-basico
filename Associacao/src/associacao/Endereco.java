package associacao;

public class Endereco {
    private String logradouro;
    private String cidade;
    
    public Endereco(String logradouro, String cidade) {
        this.logradouro = logradouro;
        this.cidade = cidade;
    }
    
// GETTERS E SETTERS (alt + insert para gerar)
    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    
    @Override
    public String toString() {
        return "Log.: " + logradouro + ", Cidade: " + cidade;
    }
    
    
    // pra imprimir um objeto precisa de um override do método toString
    // senão aparece um lixo de memória no lugar
    
    
}
