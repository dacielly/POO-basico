package excecao;

public class TratamentoExcecao {
    public static double dividir(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Não é possível dividir por zero!");
        }
        return (double) a / b;
    }
    
}
