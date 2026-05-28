package composicao;

public class Carro {
    private final Motor motor; // Composicao: Carro contem Motor

    public Carro(String tipoMotor) {
        this.motor = new Motor(tipoMotor);
    }
    
    
    public void iniciarViagem() {
        motor.ligar();
        System.out.println("Carro andando.");
    }
    
    
    
    
}
