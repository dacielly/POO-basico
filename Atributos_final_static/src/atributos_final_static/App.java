package atributos_final_static;


public class App {

    public static void main(String[] args) {
        System.out.println("");

       
        CaixaDeBanco c1 = new CaixaDeBanco(12);
        CaixaDeBanco c2 = new CaixaDeBanco(11);
        CaixaDeBanco c3 = new CaixaDeBanco(12);
        CaixaDeBanco c4 = new CaixaDeBanco(14);
        CaixaDeBanco c5 = new CaixaDeBanco(15);
        CaixaDeBanco c6 = new CaixaDeBanco(187);
        
        
        c1.iniciaAtendimento();
        c2.iniciaAtendimento();
        c3.iniciaAtendimento();
        c4.iniciaAtendimento();
        c5.iniciaAtendimento();
        c6.iniciaAtendimento();
        
        ConstMat const1 = new ConstMat(); // nem precisava
        ConstMat const2 = new ConstMat(); // nem precisava
                
        System.out.println(const1.raizDe2 == const2.raizDe2); // nao precisava
        System.out.println(const1.raizDe3 == const2.raizDe3); // nao precisava
        System.out.println(const1.raizDe5 == const2.raizDe5); // nao precisava
        
        double raizDe10 = ConstMat.raizDe2 * ConstMat.raizDe5; // uso do final static no método pricipal
        System.out.println("A raiz quadrada de 10 eh "+raizDe10);
    }
    
}
