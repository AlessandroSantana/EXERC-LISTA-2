import java.util.Scanner;

public class AnaliseAcademica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a nota da prova (0 a 10): ");
        double nota = sc.nextDouble();

        System.out.print("Digite a quantidade de exercícios entregues (0 a 10): ");
        int exercicios = sc.nextInt();

        System.out.print("Digite o percentual de presença (0 a 100): ");
        double presenca = sc.nextDouble();

        // 1. Validação dos limites das entradas
        boolean notaValida = nota >= 0.0 && nota <= 10.0;
        boolean exerciciosValidos = exercicios >= 0 && exercicios <= 10;
        boolean presencaValida = presenca >= 0.0 && presenca <= 100.0;

        if (!notaValida || !exerciciosValidos || !presencaValida) {
            System.out.println("Erro: Valores inválidos. A nota e os exercícios devem ser de 0 a 10 e a presença de 0 a 100.");
        } else {
            System.out.println("\n--- BOLETIM COMPLETO ---");
            System.out.printf("Nota da Prova: %.1f | Exercícios: %d | Presença: %.1f%%\n", nota, exercicios, presenca);
            System.out.println("------------------------");

            // 2. Regra 1: Verificação de frequência
            if (presenca < 75.0) {
                System.out.println("Status Final: REPROVADO POR FREQUÊNCIA.");
            } else {
                // 3. Regra 2: Frequência suficiente, avalia critérios de nota e exercícios
                if (nota >= 7.0) {
                    if (exercicios >= 8) {
                        System.out.println("Status Final: APROVADO!");
                    } else {
                        System.out.println("Status Final: RECUPERAÇÃO POR ATIVIDADES.");
                    }
                } else if (nota >= 5.0) { // O fluxo já garante que nota é menor que 7.0
                    System.out.println("Status Final: RECUPERAÇÃO POR NOTA.");
                } else {
                    System.out.println("Status Final: REPROVADO.");
                }

                // 4. Regra 3: Verificação de desempenho de destaque (Cumulativo)
                if (nota == 10.0 && exercicios == 10 && presenca >= 90.0) {
                    System.out.println("Menção Extra: Desempenho de destaque!");
                }
            }
        }

        sc.close();
    }
}