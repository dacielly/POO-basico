package associacao_prova;

public class App {

    public static void main(String[] args) { 
        Pessoa p1 = new Pessoa("Lima Joel");
        
        p1.adicionarPedido(new Pedido(100000000, "05/11/2002"));
        p1.adicionarPedido(new Pedido(100000001, "25/12/2002"));
        p1.exibirPedidos();
        
        
        
        Pedido a1 = new Pedido(1000002, "05/11/2002");
        a1.adicionarItem(new ItemPedido(7, 4.0f, new Produto("maçã")));
        a1.adicionarItem(new ItemPedido(7, 4.0f, new Produto("pera")));
        a1.exibirItensPedido();
    } 
}
