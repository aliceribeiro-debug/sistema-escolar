public class Professor{
    private String nome;

    
    public Professor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public void ministrarAula(Curso curso){
        System.out.println("O professor " + this.nome + " está ministrando aula no curso " + curso.getNome());
    
    }


    
}
