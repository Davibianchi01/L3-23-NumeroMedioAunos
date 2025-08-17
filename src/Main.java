import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int turmas, alunos, somaAlunos = 0;

        System.out.print("Digite a quantidade de turmas: ");
        turmas = scanner.nextInt();

        for (int i = 1; i <= turmas; i++) {
            do {
                System.out.print("Digite a quantidade de alunos da turma " + i + " (máx. 40): ");
                alunos = scanner.nextInt();
                if (alunos > 40) {
                    System.out.println("Número inválido! A turma não pode ter mais que 40 alunos.");
                }
            } while (alunos > 40);
            somaAlunos += alunos;
        }

        double media = (double) somaAlunos / turmas;
        System.out.println("Número médio de alunos por turma: " + media);
    }
}
