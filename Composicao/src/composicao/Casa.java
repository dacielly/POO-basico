package composicao;

import java.util.ArrayList;
import java.util.List;

public class Casa {
    private final List<Comodo> comodos;
    public Casa() {
        this.comodos = new ArrayList<>();
        // Composição: A casa cria seus próprios comodos
        this.comodos.add(new Comodo("Sala de Estar"));
        this.comodos.add(new Comodo("Cozinha"));
    }
    
    public Casa(String cmd1, String cmd2, String cmd3) {
        this.comodos = new ArrayList<>();
        // Composição: A casa cria seus próprios comodos
        this.comodos.add(new Comodo(cmd1));
        this.comodos.add(new Comodo(cmd2));
        this.comodos.add(new Comodo(cmd3));
    }
    
    
    void Show() {
        System.out.println("Comodos na casa:");
        for (Comodo comodo : comodos) {
            System.out.println("- " + comodo);
        }
    }
    
}
