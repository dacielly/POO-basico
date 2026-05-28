package classes_abstratas;

public class Cachorro extends Animal {
   private String raca;

   Cachorro(String nome, String raca) {
      super(nome);
      this.raca = raca;
   }

   void emitirSom() {
      System.out.println("Au au");
   }

   void show() {
      System.out.println("Cachorro: " + this.getNome());
      System.out.println("Raça: " + this.raca);
      this.emitirSom();
   }

   public void abanarRabo() {
      System.out.println(this.getNome() + " está abana o rabo.");
   }
}
