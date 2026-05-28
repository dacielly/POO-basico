package atributos_final_static;

public class Pessoa {
    String nome;
    int idade;

    // Construtores
    public Pessoa(String nome){
        this.nome = nome;
    }


    public void Show() {
        System.out.println("Nome: "+this.nome);
        System.out.println("Idade: " +this.idade + "\n");
    }

}