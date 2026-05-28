package excecao;

import java.util.Scanner;
//import javax.swing.JOptionPane;

public class App {

    
    public static void main(String[] args) {
        /////Exemplo1
        
        Scanner leia = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número: ");
            int n1 = leia.nextInt();
            System.out.print("Digite o segundo número: ");
            int n2 = leia.nextInt();
            double resultado = TratamentoExcecao.dividir(n1, n2); //metodo é estatico e pode ser usado sem criar instancia
            System.out.println("Resultado: " + resultado);
        }catch (ArithmeticException e) {
            System.out.println("Erro matemático: " + e.getMessage());
        }catch (Exception e) {
            System.out.println("Erro geral: " + e.getMessage());
        }finally {
            System.out.println("Programa encerrado.");
            leia.close();
        }
        
        ////Exemplo2
        /*
        try {
            // Entrada de dados usando DialogBox
            String valor1 = JOptionPane.showInputDialog("Digite o primeiro número");
            String valor2 = JOptionPane.showInputDialog("Digite o segundo número");
            
            int n1 = Integer.parseInt(valor1);
            int n2 = Integer.parseInt(valor2);
            
            
            //Chama o método
            double resultado = TratamentoExcecao.dividir(n1, n2);
            
            // Exibe resultado
            JOptionPane.showMessageDialog(null, "Resultado = " + resultado);
            
        } catch (ArithmeticException e) {
            JOptionPane.showMessageDialog(null, "Erro matemático: " + e.getMessage());
        }
        
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Digite apenas números inteiros!");
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }finally {
            JOptionPane.showMessageDialog(null, "Programa encerrado.");
        }
        */
        
     /////////////////// GUI  
/*
        // Exception Idade
        try {
            String entrada = JOptionPane.showInputDialog("Digite sua idade:"); //N8N
            int idade = Integer.parseInt(entrada);
            // Chama o método
            ExemploExcecaoIdade tid1 = new ExemploExcecaoIdade();
            tid1.verificarIdade(idade);
            // Mensagem caso esteja tudo certo
            JOptionPane.showMessageDialog(null, "Acesso liberado!");
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Digite apenas números!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        } finally {
            JOptionPane.showMessageDialog(null, "Fim do programa.");
        }
        */
        
        
        
        
        
 
        
    }
    
    
    
    
    
    
    
    
}