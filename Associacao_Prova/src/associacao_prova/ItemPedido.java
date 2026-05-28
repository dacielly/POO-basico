package associacao_prova;

public class ItemPedido {
   private int quantidade;
   private float preco;
   private Produto produto;


   public ItemPedido(int quantidade, float preco, Produto produto) {
       this.quantidade = quantidade;
       this.preco = preco;
       this.produto = produto;
   }


   public int getQuantidade() { return quantidade; }
   public float getPreco() { return preco; }
   public Produto getProduto() { return produto; }


   @Override
   public String toString() {
       return "Produto: " + produto.getNomeProduto()
            + " | Quantidade: " + quantidade
            + " | Preço unit.: R$" + preco
            + " | Total: R$" + (quantidade * preco);
   }

}