package classes_abstratas;

public class App {
   public App() {
   }

   public static void main(String[] args) {
      Cachorro c1 = new Cachorro("Lady Jade", "Labrador");
      c1.show();
      c1.abanarRabo();
      System.out.println();
      Gato g1 = new Gato("Lindinha", "Branco");
      g1.show();
      g1.ronronar();
      System.out.println();
      Hamster h1 = new Hamster("Julio", "ração", true);
      h1.show();
      System.out.println();
   }
}
