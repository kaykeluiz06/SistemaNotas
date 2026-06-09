import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        AlunoService service = new AlunoService();
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    cadastrarAluno(service);
                    break;

                case 2:
                    service.listarAlunos();
                    break;

                case 3:
                    editarAluno(service);
                    break;

                case 4:
                    excluirAluno(service);
                    break;

                case 0:
                    System.out.println("\nSistema encerrado.");
                    break;

                default:
                    System.out.println("\nOpção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=================================");
        System.out.println(" SISTEMA DE GESTÃO DE NOTAS ");
        System.out.println("=================================");
        System.out.println("1 - Cadastrar Aluno");
        System.out.println("2 - Listar Alunos");
        System.out.println("3 - Editar Aluno");
        System.out.println("4 - Excluir Aluno");
        System.out.println("0 - Sair");
        System.out.println("=================================");
    }

    private static void cadastrarAluno(AlunoService service) {

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Turma: ");
        String turma = scanner.nextLine();

        double nota1 = lerNota("Nota 1: ");
        double nota2 = lerNota("Nota 2: ");

        service.cadastrarAluno(nome, turma, nota1, nota2);
    }

    private static void editarAluno(AlunoService service) {

        int id = lerInteiro("Digite o ID do aluno: ");

        if (service.buscarPorId(id) == null) {
            System.out.println("\nAluno não encontrado.");
            return;
        }

        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();

        System.out.print("Nova turma: ");
        String turma = scanner.nextLine();

        double nota1 = lerNota("Nova Nota 1: ");
        double nota2 = lerNota("Nova Nota 2: ");

        service.editarAluno(id, nome, turma, nota1, nota2);
    }

    private static void excluirAluno(AlunoService service) {

        int id = lerInteiro("Digite o ID do aluno: ");
        service.excluirAluno(id);
    }

    private static int lerInteiro(String mensagem) {

        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerNota(String mensagem) {

        while (true) {
            try {
                System.out.print(mensagem);
                double nota = Double.parseDouble(scanner.nextLine());

                if (nota >= 0 && nota <= 10) {
                    return nota;
                }

                System.out.println("A nota deve estar entre 0 e 10.");

            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numérico válido.");
            }
        }
    }
}