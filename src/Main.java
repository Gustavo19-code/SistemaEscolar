import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        turma turma1 = new turma("Turma A");
        int escolha;

        do {
            System.out.println("1. Adicionar aluno");
            System.out.println("2. Listar todos os alunos");
            System.out.println("3. Buscar aluno por matrícula");
            System.out.println("4. Remover aluno");
            System.out.println("5. Calcular média da turma");
            System.out.println("6. finalizar");
            System.out.print("Escolha uma opção: ");

            escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case 1:
                    System.out.print("Digite o nome do aluno: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite a matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Digite a nota: ");
                    double nota = scanner.nextDouble();
                    scanner.nextLine(); // Consome a quebra de linha

                    Aluno novoAluno = new Aluno(nome, matricula, nota);
                    turma1.adicionarAluno(novoAluno);
                    break;

                case 2:
                    turma1.listarAlunos();
                    break;

                case 3:
                    System.out.print("Digite a matrícula do aluno que deseja buscar: ");
                    String buscaMatricula = scanner.nextLine();
                    Aluno alunoEncontrado = turma1.buscarAluno(buscaMatricula);
                    if (alunoEncontrado != null) {
                        alunoEncontrado.exibirInfo();
                    } else {
                        System.out.println("Aluno não encontrado");
                    }
                    break;

                case 4:
                    System.out.print("Digite a matrícula do aluno que deseja remover: ");
                    String removeMatricula = scanner.nextLine();
                    turma1.removerAluno(removeMatricula);
                    break;

                case 5:
                    double media = turma1.calcularMediaTurma();
                    System.out.printf("A média das notas da turma é: %.2f\n", media);
                    break;

                case 0:
                    System.out.println("Saindo do programa. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida! Por favor, escolha uma opção entre 1 e 6.");
            }
        } while (escolha != 0);

        scanner.close();
    }
}
