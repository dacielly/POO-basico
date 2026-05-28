package associacao_prova;
import java.util.ArrayList;
import java.util.List;


public class Pessoa {
   private String nome;
   private List<Pedido> pedidos;


   public Pessoa(String nome) {
       this.nome = nome;
       this.pedidos = new ArrayList<>();
   }


   public void adicionarPedido(Pedido pedido) {
       this.pedidos.add(pedido);
   }


   public void exibirPedidos() {
       System.out.println("Pedidos de " + nome + ":");
       for (Pedido pedido : pedidos) {
           System.out.println("  - " + pedido);
       }
   }
}
