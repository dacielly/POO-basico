package polimorfismo_de_sobrescrita;

import java.util.ArrayList;

public class Pessoa {

    private String nome;
    private String cpf;
    private ArrayList<Pedido> pedidos;
    private int contadorPedidos;

    public Pessoa(String nome, String cpf) {
        this.nome            = nome;
        this.cpf             = cpf;
        this.pedidos         = new ArrayList<>();
        this.contadorPedidos = 1;
    }

    public String getNome()               { return nome; }
    public String getCpf()                { return cpf; }
    public ArrayList<Pedido> getPedidos() { return pedidos; }

    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf)   { this.cpf  = cpf; }

    public Pedido criarPedido() {
        Pedido pedido = new Pedido(contadorPedidos++);
        pedidos.add(pedido);
        return pedido;
    }

    public void mostrarPedidos() {
        System.out.println("Pedidos de " + nome + ":");
        for (Pedido pedido : pedidos) {
            System.out.println("  " + pedido);
        }
    }

    @Override
    public String toString() {
        return "Pessoa: " + nome + " | CPF: " + cpf
             + " | Total de pedidos: " + pedidos.size();
    }
}