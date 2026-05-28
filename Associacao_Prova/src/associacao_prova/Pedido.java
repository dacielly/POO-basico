package associacao_prova;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
   // 1 pedido pode ter n itens
   private int idPedido;
   private String data;
   private List<ItemPedido> itensPedido;


   public Pedido(int idPedido, String data) {
       this.idPedido = idPedido;
       this.data = data;
       this.itensPedido = new ArrayList<>();
   }


   public void adicionarItem(ItemPedido itemPedido) {
       this.itensPedido.add(itemPedido);
   }


   public void exibirItensPedido() {
       System.out.println("Pedido de ID número " + idPedido + ":");
       for (ItemPedido item : itensPedido) {
           System.out.println("  - " + item);
       }
   }


   @Override
   public String toString() {
       return "ID do pedido: " + idPedido + ", data: " + data;
   }
}

