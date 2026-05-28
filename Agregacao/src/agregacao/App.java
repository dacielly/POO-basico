package agregacao;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        
        
        Motor m1 = new Motor("V8");
        Carro c1 = new Carro("F1000", m1);
        c1.Show();
        
        
        Medico medico= new Medico("Dra. Ana");
        Paciente paciente1 = new  Paciente("Carlos");
        
        medico.realizarConsulta(paciente1);
        
        
        
        Professor p1 = new Professor("Lula");
        Professor p2 = new Professor("Lilo");
        
        
        
        
        List<Professor> listaProfessores = new ArrayList<>();
        listaProfessores.add(p1);
        listaProfessores.add(p2);
        
        
        Departamento depto = new Departamento("Ciencia da Computacao", listaProfessores);
        depto.listarProfessores();
        
        depto = null;
        
        System.out.println("O departamento foi excluido, mas o professor " + p1.getNome() + " continua existindo.");
        
        
        
        
    }
    
}
