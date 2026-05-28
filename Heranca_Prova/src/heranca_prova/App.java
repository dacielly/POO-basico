package heranca_prova;

public class App {
    public static void main(String[] args) throws Exception {

        Tecnico t1 = new Tecnico("Carlos Silva", "111.111.111-11", "T2024001", "CRT-12345");
        t1.mostrarNome();
        t1.mostrarCpf();
        t1.mostrarMatricula();
        t1.mostrarCRT();
        System.out.println();

        Graduacao g1 = new Graduacao("Ana Oliveira", "222.222.222-22", "G2024100", "Ciência da Computação");
        g1.mostrarNome();
        g1.mostrarCpf();
        g1.mostrarMatricula();
        g1.mostrarCurso();
        System.out.println();


        Gerente ge1 = new Gerente("Fernanda Torres", "777.888.999-00", "Gerente de Projetos", 12000.00, "TI");
        ge1.mostrarNome();
        ge1.mostrarCpf();
        ge1.mostrarCargo();
        ge1.mostrarSalario();
        ge1.mostrarDepartamento();
        System.out.println();


        Vendedor v1 = new Vendedor("José Almeida", "123.456.789-10", "Vendedor Externo", 2500.00, 5.5);
        v1.mostrarNome();
        v1.mostrarCpf();
        v1.mostrarCargo();
        v1.mostrarSalario();
        v1.mostrarComissao();
        System.out.println();


        Assistente as1 = new Assistente("Carla Nunes", "987.654.321-00", "Assistente Administrativo", 2200.00, "Matutino");
        as1.mostrarNome();
        as1.mostrarCpf();
        as1.mostrarCargo();
        as1.mostrarSalario();
        as1.mostrarTurno();
        System.out.println();


    }
}
