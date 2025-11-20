public class Aluno {
    private String nome;
    private Boletim boletim;

    public Aluno(String nome) {
        this.nome = nome;
        this.boletim = new Boletim(); //cria o boletim automaticamente ao criar o aluno
    }

    public String getNome() {
        return nome;
    }

    public Boletim getBoletim() {
        return boletim;
    }
 
    
}
