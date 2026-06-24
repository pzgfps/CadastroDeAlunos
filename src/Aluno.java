public class Aluno {
    private String nome;
    private int idade;
    private String turma;
    private double notaGeral;

    public Aluno(String nome, int idade, String turma, double notaGeral) {
        this.nome = nome;
        this.idade = idade;
        this.turma = turma;
        this.notaGeral = notaGeral;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public double getNotaGeral() {
        return notaGeral;
    }

    public void setNotaGeral(double notaGeral) {
        this.notaGeral = notaGeral;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "Nome = '" + nome + '\'' +
                ", Idade = " + idade +
                ", Turma = " + turma + '\'' +
                ", Nota Geral = " + notaGeral +
                '}';
    }
}

