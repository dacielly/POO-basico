package heranca2;

public class ContaCo extends Conta {
    @Override
    void Sacar(double valor) {
        this.saldo -= (valor + 5); // taxa
    }
    
}
