package classes_abstratas;

public class Hamster extends Animal {
   boolean rodinha;
   private String comidaNaBochecha;

   Hamster(String nome, String comida, boolean rodinha) {
      super(nome);
      this.comidaNaBochecha = comida;
      this.rodinha = rodinha;
   }

   void emitirSom() {
      System.out.println("Sniff Sniff");
   }

   boolean irParaRodinha(boolean rodinha) {
      return rodinha;
   }

   public String getComida() {
      return this.comidaNaBochecha;
   }

   public void setComida(String comida) {
      this.comidaNaBochecha = comida;
   }

   void show() {
        System.out.println("Hamster: " + getNome());
        System.out.println (getNome() +" está com " + getComida() +" na bochecha");
        emitirSom();
        if (irParaRodinha (true)) {
            System.out.println(this.getNome() +" não foi para rodinha");
        } else {
            System.out.println(this.getNome()+" foi para rodinha");


        }
   }
}