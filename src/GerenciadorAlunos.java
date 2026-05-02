import com.sistemadenotas.entity.Aluno;

import java.util.Scanner;

public class GerenciadorAlunos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos alunos deseja cadastrar? ");
        int nAlunos = scanner.nextInt();

        System.out.print("Quantas provas foram realizadas no ano? ");
        int nProvas = scanner.nextInt();
        scanner.nextLine();

        Aluno[] turma = new Aluno[nAlunos];

        for (int i = 0; i < nAlunos; i++) {
            System.out.println("\n--- Cadastro do " + (i + 1) + "º Aluno ---");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            turma[i] = new Aluno(nome, nProvas);

            for (int j = 0; j < nProvas; j++) {
                double notaDigitada;

                while (true) {
                    System.out.print("Digite a nota da " + (j + 1) + "ª prova: ");
                    notaDigitada = scanner.nextDouble();

                    if (notaDigitada >= 0 && notaDigitada <= 10) {
                        turma[i].setNotaIndividual(j, notaDigitada);
                        break;
                    } else {
                        System.out.println("Nota inválida! A nota deve estar entre 0 e 10. Tente novamente.");
                    }
                }
            }
            scanner.nextLine();
        }

        System.out.println("\n\n======= RELATÓRIO FINAL =======");
        for (Aluno aluno : turma) {
            System.out.println("-------------------------------");
            System.out.println("Aluno: " + aluno.getNome());
            System.out.print("Notas: ");
            for (double nota : aluno.getNotas()) {
                System.out.print("[" + nota + "] ");
            }
            System.out.printf("\nMédia Final: %.2f\n", aluno.calcularMedia());
        }

        scanner.close();
    }
}