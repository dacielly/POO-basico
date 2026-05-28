package associacao;
import java.util.ArrayList;
import java.util.List;

public class Lista {
    // Criando a lista
    List <String> frutas = new ArrayList<>();
    
    // Adicionando elementos
    void Adicionar(String fruta) {
        frutas.add(fruta);
    }
    
    // Acessando elemento
    void getFruta(int i) {
        System.out.println("Fruta "+(i+1)+": " + frutas.get(i));
    }
    
    // Removendo
    void removerFruta(int i) {
        frutas.remove(i);
    }
    
    // Tamanho
    void Tamanho() {
        System.out.println("Quantidade de Frutas: "+ frutas.size());
    }
    
    // Mostrar
    void Show() {
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
    
    
}
