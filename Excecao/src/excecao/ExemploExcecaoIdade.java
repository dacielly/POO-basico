package excecao;

public class ExemploExcecaoIdade {
    // Método para validar idade
    public void verificarIdade(int idade) throws Exception {
        if (idade < 0) {
            throw new Exception("A idade não pode ser negativa");
        }
        if (idade < 18) {
            throw new Exception("Acesso permitido apenas para maiores de idade");
        }
    }
    
}
