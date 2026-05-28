package agregacao;

public class Curso {
    private String nomeCurso;
    private int cargaHoraria;  
    public Curso(String nomeCurso, int cargaHoraria) {
        this.nomeCurso = nomeCurso;
        this.cargaHoraria = cargaHoraria;
    }
    
    public void exibirCurso() {
        System.out.println("Curso: " + nomeCurso);
        System.out.println("Carga Horária: " + cargaHoraria + "h");
    }
    
}
