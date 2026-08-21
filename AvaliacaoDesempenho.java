import java.util.Scanner;

public class AvaliacaoDesempenho {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a nota de Produtividade (0 a 10): ");
        double produtividade = sc.nextDouble();

        System.out.print("Digite a nota de Qualidade (0 a 10): ");
        double qualidade = sc.nextDouble();

        System.out.print("Digite a nota de Pontualidade (0 a 10): ");
        double pontualidade = sc.nextDouble();

        // 1. Validação dos limites das notas
        boolean notaProdValida = produtividade >= 0 && produtividade <= 10;
        boolean notaQualValida = qualidade >= 0 && qualidade <= 10;
        boolean notaPontValida = pontualidade >= 0 && pontualidade <= 10;

        if (!notaProdValida || !notaQualValida || !notaPontValida) {
            System.out.println("Erro: Todas as notas devem estar rigorosamente no intervalo de 0 a 10.");
        } else {
            // 2. Cálculo da média aritmética
            double media = (produtividade + qualidade + pontualidade) / 3.0;

            // 3. Contagem de notas abaixo do limite crítico (menor que 4)
            int notasBaixas = 0;
            if (produtividade < 4.0) notasBaixas++;
            if (qualidade < 4.0) notasBaixas++;
            if (pontualidade < 4.0) notasBaixas++;

            // 4. Classificação preliminar baseada apenas na média
            String classificacao;
            if (media >= 9.0) {
                classificacao = "Excelente";
            } else if (media >= 7.0) {
                classificacao = "Bom";
            } else if (media >= 5.0) {
                classificacao = "Regular";
            } else {
                classificacao = "Insuficiente";
            }

            // 5. Aplicação das travas de penalidade
            if (notasBaixas >= 2) {
                // Se duas ou mais notas forem menores que 4, a classificação obrigatoriamente cai
                classificacao = "Insuficiente";
            } else if (notasBaixas == 1) {
                // Se apenas uma nota for menor que 4, limita o teto máximo em "Regular"
                if (classificacao.equals("Excelente") || classificacao.equals("Bom")) {
                    classificacao = "Regular";
                }
            }

            // 6. Exibição do relatório final de desempenho
            System.out.println("\n--- RELATÓRIO DE DESEMPENHO ---");
            System.out.printf("Produtividade: %.1f\n", produtividade);
            System.out.printf("Qualidade:     %.1f\n", qualidade);
            System.out.printf("Pontualidade:  %.1f\n", pontualidade);
            System.out.println("--------------------------------");
            System.out.printf("Média Final:   %.2f\n", media);
            System.out.println("Notas < 4.0:   " + notasBaixas);
            System.out.println("Classificação: " + classificacao);
        }

        sc.close();
    }
}