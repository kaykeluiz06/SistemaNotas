import java.util.ArrayList;

public class AlunoService {

    private ArrayList<Aluno> listaAlunos = new ArrayList<>();
    private int proximoId = 1;

    public void cadastrarAluno(String nome, String turma, double nota1, double nota2) {
        Aluno aluno = new Aluno(proximoId++, nome, turma, nota1, nota2);
        listaAlunos.add(aluno);

        System.out.println("\nAluno cadastrado com sucesso!");
        System.out.println("ID gerado: " + aluno.getId());
    }

    public void listarAlunos() {
        if (listaAlunos.isEmpty()) {
            System.out.println("\nNenhum aluno cadastrado.");
            return;
        }

        System.out.println("\n===== LISTA DE ALUNOS =====");

        for (Aluno aluno : listaAlunos) {
            System.out.println(aluno);
        }
    }

    public void editarAluno(int id, String nome, String turma, double nota1, double nota2) {
        Aluno aluno = buscarPorId(id);

        if (aluno != null) {
            aluno.setNome(nome);
            aluno.setTurma(turma);
            aluno.setNota1(nota1);
            aluno.setNota2(nota2);

            System.out.println("\nAluno atualizado com sucesso!");
        } else {
            System.out.println("\nAluno não encontrado.");
        }
    }

    public void excluirAluno(int id) {
        Aluno aluno = buscarPorId(id);

        if (aluno != null) {
            listaAlunos.remove(aluno);
            System.out.println("\nAluno removido com sucesso!");
        } else {
            System.out.println("\nAluno não encontrado.");
        }
    }

    public Aluno buscarPorId(int id) {
        for (Aluno aluno : listaAlunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }
}