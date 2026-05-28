package associacao_prova;

public class Produto {
   private String nomeProduto;


   public Produto(String nomeProduto) {
       this.nomeProduto = nomeProduto;
   }


   public String getNomeProduto() {
       return nomeProduto;
   }


   public void setNomeProduto(String nomeProduto) {
       this.nomeProduto = nomeProduto;
   }


   @Override
   public String toString() {
       return nomeProduto;
   }
}
