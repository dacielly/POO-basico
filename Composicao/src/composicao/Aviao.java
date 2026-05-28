package composicao;

public class Aviao {
    private String tipo;
    private String numSerie;
    private int capacidade;

    public Aviao(String tipo, String numSerie, int capacidade) {
        this.tipo = tipo;
        this.numSerie = numSerie;
        this.capacidade = capacidade;
    }

    public String getTipo() {
        return tipo;
    }
    public String getNumSerie() {
        return numSerie;
    }
    public int getCapacidade() {
        return capacidade;
    }

}