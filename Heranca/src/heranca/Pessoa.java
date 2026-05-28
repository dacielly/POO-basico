package heranca;


public class Pessoa {
    String nome;
    int idade;

    // Construtores
    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }


    public void Mostrar() {
        System.out.println("Nome: "+this.nome);
        System.out.println("Idade: " +this.idade + "\n");
    }

}