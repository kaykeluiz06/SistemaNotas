public class Aluno {
    private int id;
    private String nome;
    private String turma;
    private double nota1;
    private double nota2;

    public Aluno(int id, String nome, String turma, double nota1, double nota2) {
        this.id = id;
        this.nome = nome;
        this.turma = turma;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2.0;
    }

    public String verificarStatus() {
        return calcularMedia() >= 6.0 ? "Aprovado" : "Reprovado";
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Nome: %-20s | Turma: %-10s | Nota 1: %.1f | Nota 2: %.1f | Média: %.1f | Status: %s",
                id, nome, turma, nota1, nota2, calcularMedia(), verificarStatus());
    }
}