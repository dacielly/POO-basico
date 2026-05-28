package heranca;

public class App {
    public static void main(String[] args) throws InterruptedException {
        Animal a1 = new Animal();
        a1.nome = "Galinha";
        a1.idade = 2;
        a1.emitirSom();
        a1.Mostrar();

        
        Pessoa p1 = new Pessoa("Reis", 50);
        p1.Mostrar();
        
        
        Aluno al1 = new Aluno("Henrique", 50, "300.02-1");
        al1.Mostrar();
        
        
        Cachorro c1 = new Cachorro();
        c1.nome = "Cão";
        c1.idade = 5;
        c1.emitirSom();
        c1.Mostrar();
    }
    
}
