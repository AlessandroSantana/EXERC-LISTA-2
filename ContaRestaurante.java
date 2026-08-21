import java.util.Scanner;

public class ContaRestaurante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor total consumido (R$): ");
        double valorConsumido = sc.nextDouble();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Qualidade do atendimento (OTIMO / BOM / REGULAR): ");
        String atendimento = sc.nextLine().toUpperCase().trim();

        System.out.print("Digite a quantidade de pessoas na mesa: ");
        int pessoas = sc.nextInt();

        // 1. Validação dos dados de entrada
        boolean valorValido = valorConsumido > 0;
        boolean pessoasValidas = pessoas > 0;
        boolean atendimentoValido = atendimento.equals("OTIMO") || 
                                    atendimento.equals("BOM") || 
                                    atendimento.equals("REGULAR");

        if (!valorValido) {
            System.out.println("Erro: O valor consumido deve ser maior que zero.");
        } else if (!pessoasValidas) {
            System.out.println("Erro: A quantidade de pessoas deve ser maior que zero.");
        } else if (!atendimentoValido) {
            System.out.println("Erro: Qualidade do atendimento inválida! Escolha OTIMO, BOM ou REGULAR.");
        } else {
            // 2. Definição da taxa de serviço por atendimento
            double percentualTaxa = 0.0;
            switch (atendimento) {
                case "OTIMO":
                    percentualTaxa = 0.15; // 15%
                    break;
                case "BOM":
                    percentualTaxa = 0.10; // 10%
                    break;
                case "REGULAR":
                    percentualTaxa = 0.05; // 5%
                    break;
            }

            // 3. Cálculo dos descontos acumulativos (sobre o consumo antes da taxa)
            double percentualDesconto = 0.0;

            // Regra 1: Mesas com 6 ou mais pessoas
            if (pessoas >= 6) {
                percentualDesconto += 0.05; // +5%
            }

            // Regra 2: Consumo superior a R$ 500
            if (valorConsumido > 500.00) {
                percentualDesconto += 0.05; // +5%
            }

            // Aplicação dos descontos
            double valorDesconto = valorConsumido * percentualDesconto;
            double consumoComDesconto = valorConsumido - valorDesconto;

            // 4. Cálculo da taxa de serviço
            double valorTaxaServico = consumoComDesconto * percentualTaxa;

            // 5. Cálculo do total final
            double totalFinal = consumoComDesconto + valorTaxaServico;
            double valorPorPessoa = totalFinal / pessoas;

            // 6. Exibição da conta detalhada
            System.out.println("\n--- EXTRATO DETALHADO DA CONTA ---");
            System.out.printf("Valor consumido bruto: R$ %.2f\n", valorConsumido);
            System.out.printf("Descontos aplicados:   R$ %.2f (%d%% acumulado)\n", valorDesconto, (int)(percentualDesconto * 100));
            System.out.printf("Consumo líquido:       R$ %.2f\n", consumoComDesconto);
            System.out.printf("Taxa de serviço (%s): R$ %.2f\n", atendimento, valorTaxaServico);
            System.out.println("----------------------------------");
            System.out.printf("VALOR TOTAL FINAL:     R$ %.2f\n", totalFinal);
            System.out.printf("Divisão por pessoa (%d): R$ %.2f por cliente\n", pessoas, valorPorPessoa);
        }

        sc.close();
    }
}

