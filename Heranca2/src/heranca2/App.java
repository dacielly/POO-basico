package heranca2;

import java.time.LocalDate;


public class App {

    public static void main(String[] args) {
        ContaPoup cp1 = new ContaPoup();
        cp1.nome = "Reis";
        cp1.dataAbertura(LocalDate.now());
        cp1.Depositar(1000);
        cp1.Sacar(400);
        cp1.mostrarSaldo();
        cp1.Mostrar();
        
        ContaCo cc1 = new ContaCo();
        cc1.nome = "Henrique";
        cc1.dataAbertura(LocalDate.of(2000,01,23));
        cc1.Depositar(1500);
    }
    
}
