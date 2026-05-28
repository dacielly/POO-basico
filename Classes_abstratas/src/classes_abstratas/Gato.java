package classes_abstratas;

public class Gato extends Animal {
   private String corPelo;

   Gato(String nome, String corPelo) {
      super(nome);
      this.corPelo = corPelo;
   }

   void emitirSom() {
      System.out.println("miau....");
   }

   void show() {
      System.out.println("Gato: " + this.getNome());
      System.out.println("Cor do pelo: " + this.corPelo);
      this.emitirSom();
   }

   public void ronronar() {
      System.out.println(this.getNome() + " está ronronando.");
   }
}
