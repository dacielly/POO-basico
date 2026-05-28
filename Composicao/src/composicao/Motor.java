package composicao;

public class Motor {
    private String tipo;

    public Motor(String tipo) {
        this.tipo = tipo;
    }
    
   public void ligar() {
       System.out.println("Motor " + tipo + " ligado.");
   }
    
}
