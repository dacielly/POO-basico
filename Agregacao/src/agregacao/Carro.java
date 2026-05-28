package agregacao;

public class Carro {
    private String modelo;
    private Motor motor; // Agregação: Carro "tem" um Motor
    
    
    
    // O motor é passado, não criado dentro do Carro
    public Carro(String modelo, Motor motor) {
        this.modelo = modelo;
        this.motor = motor;
    }
    
    
    
    void Show() {
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Motor: "+ motor.getTipo());
    }
    
}
