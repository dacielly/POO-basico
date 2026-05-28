package associacao;

public class App {

    public static void main(String[] args) {
        
        Curso curso = new Curso("Engenharia de Software", 3600);
        Aluno aluno = new Aluno("Carlos", 20, "20231234", curso);
        aluno.exibirAluno();
        
        Endereco e1 = new Endereco("Avenida A", "Manaus");
        Pessoa2 p2 = new Pessoa2("João", e1);
        
        // Demonstração de Pessoa2
        System.out.println("Nome -> " + p2.getNome());
        System.out.println("Logradouro -> " + p2.getEndereco().getLogradouro());
        System.out.println("Cidade -> " + p2.getEndereco().getCidade());
        
        // O ideal
        System.out.println(e1);
        
        
        // Lista
        Lista l1 = new Lista();
        l1.Adicionar("Maçã");
        l1.Adicionar("Banana");
        l1.Adicionar("Pêra");
        l1.Show();
        l1.Tamanho();
        l1.getFruta(0);
        l1.removerFruta(0);
        l1.Show();
        
        
        Pessoa3 p3 = new Pessoa3("Lima Joel");
        
        p3.adicionarEndereco(new Endereco("Rua A", "São Paulo"));
        p3.adicionarEndereco(new Endereco("Av. B", "Rio de Janeiro"));
        p3.exibirEnderecos();
        
        Endereco end1 = new Endereco("Rua 0","Cidade Nova");
        p3.adicionarEndereco(end1);
        p3.exibirEnderecos(); 
        

        /*
        PessoaN pes1 = new PessoaN("Carlos");
        PessoaN pes2 = new PessoaN("Ana");
        PessoaN pes3 = new PessoaN("João");

        EnderecoN ende1 = new EnderecoN("Rua das Flores", "Manaus");
        EnderecoN ende2 = new EnderecoN("Av. Brasil", "São Paulo");

        // Carlos mora nos dois endereços
        pes1.adicionarEndereco(ende1);
        pes1.adicionarEndereco(ende2);

        // Ana também mora nos dois endereços
        pes2.adicionarEndereco(ende1);
        pes2.adicionarEndereco(ende2);

        // João mora só no end1
        pes3.adicionarEndereco(ende1);

        // Lado Pessoa: quais endereços cada um tem
        pes1.exibirEnderecos();
        pes2.exibirEnderecos();
        pes3.exibirEnderecos();
*/
        
        
        
        
    }
    
}
