package polimorfismo_de_sobrescrita;

import java.util.ArrayList;

public class Pedido {

    private int numeroPedido;
    private ArrayList<ItemPedido> itensPedido;

    public Pedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
        this.itensPedido  = new ArrayList<>();
    }

    public int getNumeroPedido()                   { return numeroPedido; }
    public ArrayList<ItemPedido> getItensPedido()  { return itensPedido; }

    public void colocarItemPedido(Produto produto, int quantidade, double preco) {
        ItemPedido item = new ItemPedido(produto, quantidade, preco);
        itensPedido.add(item);
    }

    public void mostrarItensPedido() {
        System.out.println("Itens do pedido " + numeroPedido + ":");
        for (ItemPedido item : itensPedido) {
            System.out.println("  " + item);
        }
    }

    @Override
    public String toString() {
        return "Pedido numero: " + numeroPedido
             + " | Total de itens: " + itensPedido.size();
    }
}