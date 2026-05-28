package heranca;


public class Animal {
    String nome;
    int idade;
    
    void emitirSom() {
        System.out.println("\nAnimal fazendo som");
    }
    
    public void Mostrar() {
        System.out.println("Nome: "+ this.nome);
        System.out.println("Idade: "+ this.idade + "\n");
    }
    
}
