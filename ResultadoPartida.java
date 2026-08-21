import java.util.Scanner;

public class ResultadoPartida {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o nome do Time A: ");
        String timeA = sc.nextLine();
        System.out.print("Gols do " + timeA + ": ");
        int golsA = sc.nextInt();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite o nome do Time B: ");
        String timeB = sc.nextLine();
        System.out.print("Gols do " + timeB + ": ");
        int golsB = sc.nextInt();

        // 1. Validação de dados de entrada
        if (golsA < 0 || golsB < 0) {
            System.out.println("Erro: A quantidade de gols não pode ser negativa.");
        } else {
            // 2. Definição do resultado da partida
            String resultado;
            if (golsA > golsB) {
                resultado = "Vencedor: " + timeA;
            } else if (golsB > golsA) {
                resultado = "Vencedor: " + timeB;
            } else {
                resultado = "Resultado: Empate";
            }

            // 3. Classificação pelo total de gols
            int totalGols = golsA + golsB;
            String classificacao;

            if (totalGols == 0) {
                classificacao = "Sem gols";
            } else if (totalGols <= 3) {
                classificacao = "Poucos gols";
            } else if (totalGols <= 6) {
                classificacao = "Jogo movimentado";
            } else {
                classificacao = "Muitos gols";
            }

            // 4. Exibição do relatório final
            System.out.println("\n--- RESUMO DA PARTIDA ---");
            System.out.printf("%s %d x %d %s\n", timeA, golsA, golsB, timeB);
            System.out.println(resultado);
            System.out.println("Total de gols: " + totalGols);
            System.out.println("Classificação do jogo: " + classificacao);
        }

        sc.close();
    }
}
