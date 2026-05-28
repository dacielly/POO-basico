package atributos_final_static;


public class CaixaDeBanco {
    static private int numCliente;
    private int numCaixa;
    
    CaixaDeBanco(int n) {
        numCaixa = n;
        numCliente = 0;
        System.out.println("Caixa " + numCaixa + " iniciou operação.");
    }
    
    public void iniciaAtendimento(){
        numCliente +=1;
        System.out.println("Cliente com senha número " + numCliente);
        System.out.println(" favor dirigir-se ao caixa número " + numCaixa);
    }
    
}