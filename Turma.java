import java.util.ArrayList;
import java.util.List;

public class Turma {
    
    private String nome;
    private List<Aluno> alunos = new ArrayList<>();

    public Turma(String nome) {
        this.nome = nome;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void listarAlunos() {
        System.out.println("Alunos na turma " + nome + ":");
        for (Aluno aluno : alunos) { //for para percorrer a lista de alunos
            System.out.println("- " + aluno.getNome());
        }
    }
        
    
}
