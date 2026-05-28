package heranca;

/**
 *
 * Animal é a superclasse de cachorro
 */
public class Cachorro extends Animal{
    @Override //Garante que o metodo da superclasse foi sobrescrito,Override é pra sobrescrever um metodo da classe pai
    void emitirSom() {
        System.out.println("Cachorro latindo");
    }
    
}
