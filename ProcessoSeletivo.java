import java.util.Scanner;

public class ProcessoSeletivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a nota da prova técnica (0 a 10): ");
        double notaTecnica = sc.nextDouble();

        System.out.print("Digite a nota da entrevista (0 a 10): ");
        double notaEntrevista = sc.nextDouble();

        System.out.print("Digite os anos de experiência: ");
        int anosExperiencia = sc.nextInt();

        // 1. Validação de dados de entrada incorretos
        if (notaTecnica < 0 || notaTecnica > 10 || notaEntrevista < 0 || notaEntrevista > 10 || anosExperiencia < 0) {
            System.out.println("Erro: Valores inválidos inseridos. As notas devem ser de 0 a 10 e a experiência positiva.");
        } else {
            // 2. Avaliação dos critérios mínimos das etapas
            boolean passouTecnica = notaTecnica >= 7.0;
            boolean passouEntrevista = notaEntrevista >= 6.0;

            System.out.println("\n--- RESULTADO DA AVALIAÇÃO ---");

            if (passouTecnica && passouEntrevista) {
                // 3. Classificação por tempo de experiência se atingiu as notas mínimas
                if (anosExperiencia >= 2) {
                    System.out.println("Status final: APROVADO!");
                    System.out.println("Parabéns, você preenche todos os requisitos da vaga.");
                } else {
                    System.out.println("Status final: CADASTRO RESERVA.");
                    System.out.println("Motivo: Pontuação atingida, porém experiência inferior a 2 anos.");
                }
            } else {
                // 4. Identificação detalhada do motivo da reprovação
                System.out.println("Status final: REPROVADO.");
                System.out.println("Motivo(s):");
                
                if (!passouTecnica) {
                    System.out.printf(" - Desempenho insuficiente na Prova Técnica. Nota obtida: %.1f (Mínimo: 7.0).\n", notaTecnica);
                }
                if (!passouEntrevista) {
                    System.out.printf(" - Desempenho insuficiente na Entrevista. Nota obtida: %.1f (Mínimo: 6.0).\n", notaEntrevista);
                }
            }
        }

        sc.close();
    }
}

