public class Aluno {
    private String nome;
    private String matricula;
    private double nota;


    public Aluno(String nome, String matricula, double nota) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota = nota;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getNota() {
        return nota;
    }


    public void setNome(String nome) {this.nome = nome;}

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }


    public void setNota(double nota) {
        this.nota = nota;
    }

    // exibir info
    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota: " + nota);
    }
}
