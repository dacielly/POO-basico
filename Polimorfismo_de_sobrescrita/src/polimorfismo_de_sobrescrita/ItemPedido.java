package polimorfismo_de_sobrescrita;

public class ItemPedido {

    private Produto produto;
    private int     quantidade;
    private double  preco;

    public ItemPedido(Produto produto, int quantidade, double preco) {
        this.produto    = produto;
        this.quantidade = quantidade;
        this.preco      = preco;
    }

    public Produto getProduto()            { return produto; }
    public int     getQuantidade()         { return quantidade; }
    public double  getPreco()             { return preco; }

    public void setProduto(Produto produto)    { this.produto    = produto; }
    public void setQuantidade(int quantidade)  { this.quantidade = quantidade; }
    public void setPreco(double preco)         { this.preco      = preco; }

    @Override
    public String toString() {
        return "Item: " + produto.getNome()
             + " | Quantidade: " + quantidade
             + " | Preco: R$ " + preco;
    }
}