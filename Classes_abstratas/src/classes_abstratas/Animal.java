package classes_abstratas;

public abstract class Animal {
   private String nome;

   Animal(String nome) {
      this.nome = nome;
   }

   public String getNome() {
      return this.nome;
   }

   public void setNome(String nome) {
      this.nome = nome;
   }

   abstract void emitirSom();

   abstract void show();
}
