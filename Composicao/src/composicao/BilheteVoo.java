package composicao;

public class BilheteVoo {
    private Pessoa cliente;
    private String assento;

    public BilheteVoo(Pessoa cliente, String assento) {
        this.cliente = cliente;
        this.assento = assento;
    }

    public void show(String numVoo, Aviao av) {
        System.out.println("-----------------------------------");
        System.out.println("NÚMERO DO VOO: " + numVoo);
        System.out.println("Cliente: " + this.cliente.getNome() + " ("
        + this.cliente.getIdade() + " anos)");
        System.out.println("Assento: " + this.assento);
        System.out.println("Aeronave: " + av.getTipo() + " [Série: "
        + av.getNumSerie() + "]");
        System.out.println("-----------------------------------");
    }

    public Pessoa getCliente() {
        return cliente;
    }
}