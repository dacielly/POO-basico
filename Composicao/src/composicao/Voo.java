package composicao;

import java.util.ArrayList;
import java.util.List;

public class Voo {
    private String numeroVoo;
    private Aviao aeronave;
    private List<BilheteVoo> listaPassageiros; // Guarda a lista de bilhetes vendidos

    public Voo(String numeroVoo, Aviao aeronave) {
        this.numeroVoo = numeroVoo;
        this.aeronave = aeronave;
        this.listaPassageiros = new ArrayList<>();
    }

    // Regra de Negócio: Valida a capacidade antes de vender o bilhete
    public boolean venderBilhete(Pessoa passageiro, String assento) {
        if (listaPassageiros.size() >= aeronave.getCapacidade()) {
            System.out.println("Erro: Não foi possível emitir bilhete para "
            + passageiro.getNome() + ". O voo " + numeroVoo
            + " está LOTADO!");
            return false;
        }
       
        // Cria o bilhete e adiciona na lista do voo
        BilheteVoo novoBilhete = new BilheteVoo(passageiro, assento);
        listaPassageiros.add(novoBilhete);
        System.out.println("Bilhete emitido com sucesso para "
        + passageiro.getNome() + " no assento " + assento);
        return true;
    }

    // Exibe o manifesto de passageiros e detalhes do voo
    public void exibirManifesto() {
        System.out.println("\n=== MANIFESTO DO VOO " + numeroVoo + " ===");
        System.out.println("Aeronave: " + aeronave.getTipo() + " | Vagas Totais: " + aeronave.getCapacidade());
        System.out.println("Passageiros a bordo: " + listaPassageiros.size());
       
        for (BilheteVoo bilhete : listaPassageiros) {
            bilhete.show(this.numeroVoo, this.aeronave);
        }
    }
}