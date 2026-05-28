package polimorfismo_de_sobrescrita;

public class App {

    public static void main(String[] args) {

        // Criando produtos
        Produto notebook   = new Produto("Notebook Dell");
        Produto mouse      = new Produto("Mouse Gamer");
        Produto teclado    = new Produto("Teclado Mecanico");
        Produto headset    = new Produto("Headset");

        // Criando pessoas
        Pessoa ana   = new Pessoa("Ana Lima", "111.222.333-44");
        Pessoa bruno = new Pessoa("Bruno Souza", "555.666.777-88");

        System.out.println(ana);
        System.out.println(bruno);
        System.out.println();

        // Ana cria dois pedidos
        Pedido pedidoAna1 = ana.criarPedido();
        pedidoAna1.colocarItemPedido(notebook, 1, 4500.00);
        pedidoAna1.colocarItemPedido(mouse,    2, 150.00);

        Pedido pedidoAna2 = ana.criarPedido();
        pedidoAna2.colocarItemPedido(teclado, 1, 300.00);
        pedidoAna2.colocarItemPedido(headset, 1, 250.00);

        // Bruno cria um pedido
        Pedido pedidoBruno = bruno.criarPedido();
        pedidoBruno.colocarItemPedido(mouse,   1, 180.00);
        pedidoBruno.colocarItemPedido(teclado, 2, 290.00);

        // Mostrando pedidos de Ana
        ana.mostrarPedidos();
        System.out.println();
        pedidoAna1.mostrarItensPedido();
        System.out.println();
        pedidoAna2.mostrarItensPedido();
        System.out.println();

        // Mostrando pedidos de Bruno
        bruno.mostrarPedidos();
        System.out.println();
        pedidoBruno.mostrarItensPedido();
    }
}