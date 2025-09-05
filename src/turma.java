import java.util.ArrayList;

public class turma {
        private final String turma;
        private final ArrayList<Aluno> alunos;

        public turma(String turma) {
            this.turma = turma;
            this.alunos = new ArrayList<>();
        }


        public void adicionarAluno(Aluno aluno) {
            if (buscarAluno(aluno.getMatricula()) != null) {
                System.out.println("não é possivel adicionar,tenten novamente");
            } else {
                alunos.add(aluno);
                System.out.println("o aluno "+aluno.getNome()+"adicionaod com sucesso");
            }
        }

        // Exibe todos os alunos cadastrados
        public void listarAlunos() {
            if (alunos.isEmpty()) {
                System.out.println("aluno não existe,tente novamente");
            } else {
                System.out.println(" " + turma);
                for (Aluno aluno : alunos) {
                    aluno.exibirInfo();
                }
            }
        }

        // Busca um aluno pela matrícula e retorna o objeto Aluno
        public Aluno buscarAluno(String matricula) {
            for (Aluno aluno : alunos) {
                if (aluno.getMatricula().equals(matricula)) {
                    return aluno;
                }
            }
            return null;
        }

        // Remove um aluno
        public void removerAluno(String matricula) {
            Aluno alunoParaRemover = buscarAluno(matricula);
            if (alunoParaRemover != null) {
                alunos.remove(alunoParaRemover);
                System.out.println("remoção bem concluida");
            } else {
                System.out.println("Erro: Aluno não encontrado.");
            }
        }

        // Calcula e retorna a média das notas da turma
        public double calcularMediaTurma() {
            if (alunos.isEmpty()) {
                return 0.0;
            }

            double somaDasNotas = 0;
            for (Aluno aluno : alunos) {
                somaDasNotas += aluno.getNota();
            }
            return somaDasNotas / alunos.size();
        }

}