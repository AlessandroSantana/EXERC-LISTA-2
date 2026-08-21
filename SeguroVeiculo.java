import java.util.Scanner;

public class SeguroVeiculo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a idade do motorista: ");
        int idade = sc.nextInt();

        System.out.print("Digite a quantidade de anos de habilitação: ");
        int anosHabilitacao = sc.nextInt();

        System.out.print("Digite o valor base do seguro (R$): ");
        double valorBase = sc.nextDouble();

        // 1. Validação rigorosa dos dados de entrada
        if (idade < 0 || anosHabilitacao < 0 || valorBase <= 0) {
            System.out.println("Erro: Idade, tempo de habilitação ou valor base não podem ser negativos/nulos.");
        } else if (anosHabilitacao > idade) {
            System.out.println("Erro: O tempo de habilitação não pode ser maior que a idade do motorista.");
        } else {
            double percentualIdade = 0.0;
            double percentualHabilitacao = 0.0;

            // 2. Regra de acréscimo por faixa de idade
            if (idade < 21) {
                percentualIdade = 0.20; // 20%
            } else if (idade <= 25) {
                percentualIdade = 0.10; // 10%
            } else {
                percentualIdade = 0.0;  // Sem acréscimo
            }

            // 3. Regra de acréscimo por tempo de habilitação (independente)
            if (anosHabilitacao < 2) {
                percentualHabilitacao = 0.15; // 15% sobre o valor base
            }

            // 4. Cálculo dos valores financeiros
            double acrescimoIdade = valorBase * percentualIdade;
            double acrescimoHabilitacao = valorBase * percentualHabilitacao;
            double valorFinal = valorBase + acrescimoIdade + acrescimoHabilitacao;

            // 5. Exibição da apólice final
            System.out.println("\n--- CÁLCULO DA APÓLICE DE SEGURO ---");
            System.out.printf("Valor base do seguro:      R$ %.2f\n", valorBase);
            System.out.printf("Acréscimo por idade:       R$ %.2f (%.0f%%)\n", acrescimoIdade, (percentualIdade * 100));
            System.out.printf("Acréscimo por experiência: R$ %.2f (%.0f%%)\n", acrescimoHabilitacao, (percentualHabilitacao * 100));
            System.out.println("------------------------------------");
            System.out.printf("Valor final do seguro:     R$ %.2f\n", valorFinal);
        }

        sc.close();
    }
}
