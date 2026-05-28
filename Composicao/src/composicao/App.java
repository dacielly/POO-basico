package composicao;

public class App {

    public static void main(String[] args) {
        ///// Composição Casa
        Casa Casa1 = new Casa();
        Casa1.Show();
        // Se o objeto Casa for destruido, os Comodos deixam de existir.
        
        Casa casa2 = new Casa("Quarto","Cozinha","Banheiro");
        casa2.Show();
        
        // Composição Carro com Motor
        Carro carro2 = new Carro("W16");
        carro2.iniciarViagem();
        // Se meu Carro for destruido, o Motor tambem será.
        
        
        
        
        
        ///// Composição Voo
        // 1. Criamos um avião pequeno com capacidade para apenas 2 pessoas (para testar o limite)
        Aviao aviaoPequeno = new Aviao("Cessna Caravan", "PT-XPT", 2);

        // 2. Criamos o voo
        Voo vooManaus = new Voo("VOO-123", aviaoPequeno);

        // 3. Criamos os passageiros
        Pessoa p1 = new Pessoa("Ana Souza", 28);
        Pessoa p2 = new Pessoa("Carlos Lima", 45);
        Pessoa p3 = new Pessoa("Juliana Costa", 32); // Este vai estourar o limite

        // 4. Tentativa de vendas de bilhetes
        System.out.println("=== Iniciando Venda de Bilhetes ===");
        vooManaus.venderBilhete(p1, "A1");
        vooManaus.venderBilhete(p2, "A2");
        vooManaus.venderBilhete(p3, "B1"); // Deve falhar pela regra de capacidade

        // 5. Exibe o relatório final do voo
        vooManaus.exibirManifesto();
        
        
        
    }
    
}
