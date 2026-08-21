import java.util.Scanner;

public class ResultadoCampeonato {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados do Time A
        System.out.print("Digite os gols do Time A: ");
        int golsA = sc.nextInt();
        System.out.print("Digite os pontos do Time A antes do jogo: ");
        int pontosAnterioresA = sc.nextInt();

        // Entrada de dados do Time B
        System.out.print("Digite os gols do Time B: ");
        int golsB = sc.nextInt();
        System.out.print("Digite os pontos do Time B antes do jogo: ");
        int pontosAnterioresB = sc.nextInt();

        // 1. Regra 1: Validação de gols e pontos negativos
        if (golsA < 0 || golsB < 0 || pontosAnterioresA < 0 || pontosAnterioresB < 0) {
            System.out.println("Erro: Gols e pontuações não podem ser valores negativos.");
        } else {
            String resultadoPartida = "";
            int pontosGanhosA = 0;
            int pontosGanhosB = 0;

            // 2. Regra 2: Identificar vencedor ou empate
            if (golsA > golsB) {
                resultadoPartida = "Vitória do Time A";
                pontosGanhosA = 3;
                pontosGanhosB = 0;
            } else if (golsB > golsA) {
                resultadoPartida = "Vitória do Time B";
                pontosGanhosA = 0;
                pontosGanhosB = 3;
            } else {
                resultadoPartida = "Empate";
                pontosGanhosA = 1;
                pontosGanhosB = 1;
            }

            // 3. Regra 3: Atualizar os pontos de cada time
            int pontosAtuaisA = pontosAnterioresA + pontosGanhosA;
            int pontosAtuaisB = pontosAnterioresB + pontosGanhosB;

            // Exibição do relatório do jogo
            System.out.println("\n--- RELATÓRIO DA RODADA ---");
            System.out.printf("Placar: Time A %d x %d Time B\n", golsA, golsB);
            System.out.println("Resultado do jogo: " + resultadoPartida);
            System.out.println("---------------------------");
            System.out.printf("Pontuação final Time A: %d ponto(s)\n", pontosAtuaisA);
            System.out.printf("Pontuação final Time B: %d ponto(s)\n", pontosAtuaisB);
            System.out.println("---------------------------");

            // 4. Regra 4 e 5: Verificar classificação e igualdade pós-partida
            if (pontosAtuaisA > pontosAtuaisB) {
                System.out.println("Classificação: O Time A ficou com mais pontos após a partida.");
            } else if (pontosAtuaisB > pontosAtuaisA) {
                System.out.println("Classificação: O Time B ficou com mais pontos após a partida.");
            } else {
                System.out.println("Classificação: Os dois times terminaram com a mesma pontuação.");
            }
        }

        sc.close();
    }
}