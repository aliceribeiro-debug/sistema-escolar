public class Main {
    public static void main(String[] args) {

        // Associação
        Professor prof = new Professor("Leonardo");
        Curso curso = new Curso("Projeto Orientado a Objetos");
        prof.ministrarAula(curso);

        // Agregação
        Aluno a1 = new Aluno("Alice");
        Aluno a2 = new Aluno("João");

        Turma turma = new Turma("5° Período");
        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);
        turma.listarAlunos();

        // Composição
        a1.getBoletim().setMedia(8.5);
        System.out.println("Média do boletim de " + a1.getNome() + ": " + a1.getBoletim().getMedia());

        // Interface
        IAvaliacao prova = new Prova();
        IAvaliacao trabalho = new Trabalho();

        prova.avaliar();
        trabalho.avaliar();

    }
}
