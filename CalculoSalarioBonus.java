import java.util.Scanner;

public class CalculoSalarioBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o salário fixo do vendedor (R$): ");
        double salarioFixo = sc.nextDouble();

        System.out.print("Digite o valor total vendido no mês (R$): ");
        double totalVendido = sc.nextDouble();

        // 1. Validação simples para evitar valores negativos
        if (salarioFixo < 0 || totalVendido < 0) {
            System.out.println("Erro: O salário e as vendas não podem ser negativos.");
        } else {
            double percentualBonus = 0.0;
            double premioFixo = 0.0;

            // 2. Definição do percentual de bônus sobre o salário
            if (totalVendido <= 5000.00) {
                percentualBonus = 0.0;
            } else if (totalVendido <= 10000.00) {
                percentualBonus = 0.05; // 5%
            } else {
                percentualBonus = 0.10; // 10%
            }

            // 3. Verificação do prêmio fixo adicional (acumulativo)
            if (totalVendido > 20000.00) {
                premioFixo = 300.00;
            }

            // 4. Cálculos dos valores financeiros
            double valorBonus = salarioFixo * percentualBonus;
            double salarioFinal = salarioFixo + valorBonus + premioFixo;

            // 5. Exibição do contracheque detalhado
            System.out.println("\n--- DETALHAMENTO DO SALÁRIO ---");
            System.out.printf("Salário fixo:   R$ %.2f\n", salarioFixo);
            System.out.printf("Bônus aplicado: R$ %.2f (%.0f%%)\n", valorBonus, (percentualBonus * 100));
            System.out.printf("Prêmio extra:   R$ %.2f\n", premioFixo);
            System.out.println("--------------------------------");
            System.out.printf("Salário final:  R$ %.2f\n", salarioFinal);
        }

        sc.close();
    }
}
