package heranca2;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Conta {
    String nome;
    double saldo;
    String dtAbertura;
    
    void dataAbertura(LocalDate d) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.dtAbertura = d.format(formatter);
    }
    
    void Depositar(double valor) {
        this.saldo += valor;
    }
    
    void Sacar(double valor) {
        this.saldo -= valor;
    }
    
    void mostrarSaldo(){
        System.out.println("Saldo: "+this.saldo);
    }
    
    void Mostrar() {
        System.out.println("Nome: "+this.nome);
        System.out.println("Saldo: "+this.saldo);
        System.out.println("Data de Abertura: "+this.dtAbertura);
    }
    
}
