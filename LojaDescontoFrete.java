import java.util.Scanner;

public class LojaDescontoFrete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor da compra (R$): ");
        double valorCompra = sc.nextDouble();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite o estado de destino (RS / SC / PR): ");
        String estado = sc.nextLine().toUpperCase().trim();

        System.out.print("O cliente é Premium? (S / N): ");
        String ehPremium = sc.nextLine().toUpperCase().trim();

        // 1. Validação de dados de entrada
        boolean valorValido = valorCompra > 0;
        boolean estadoValido = estado.equals("RS") || estado.equals("SC") || estado.equals("PR");
        boolean premiumValido = ehPremium.equals("S") || ehPremium.equals("N");

        if (!valorValido) {
            System.out.println("Erro: O valor da compra deve ser maior que zero.");
        } else if (!estadoValido) {
            System.out.println("Erro: Estado inválido! Atendemos apenas RS, SC ou PR.");
        } else if (!premiumValido) {
            System.out.println("Erro: Opção de cliente premium inválida! Digite apenas 'S' ou 'N'.");
        } else {
            // 2. Cálculo do Desconto
            double percentualDesconto = 0.0;

            if (ehPremium.equals("S")) {
                percentualDesconto = 0.10; // 10% para Premium
            } else if (valorCompra > 500.00) {
                percentualDesconto = 0.05; // 5% para comum acima de R$ 500
            }

            double valorDesconto = valorCompra * percentualDesconto;
            double valorComDesconto = valorCompra - valorDesconto;

            // 3. Definição do Frete por Estado
            double valorFrete = 0.0;
            switch (estado) {
                case "RS":
                    valorFrete = 20.00;
                    break;
                case "SC":
                    valorFrete = 30.00;
                    break;
                case "PR":
                    valorFrete = 35.00;
                    break;
            }

            // 4. Verificação da Regra de Frete Grátis
            boolean ganhouFreteGratis = false;
            if (valorComDesconto >= 700.00) {
                valorFrete = 0.00;
                ganhouFreteGratis = true;
            }

            // 5. Cálculo do Total Final
            double totalFinal = valorComDesconto + valorFrete;

            // 6. Exibição do Cupom Fiscal Detalhado
            System.out.println("\n--- RESUMO DA COMPRA ---");
            System.out.printf("Valor original: R$ %.2f\n", valorCompra);
            System.out.printf("Desconto (%d%%): R$ %.2f\n", (int)(percentualDesconto * 100), valorDesconto);
            System.out.printf("Subtotal:       R$ %.2f\n", valorComDesconto);
            
            if (ganhouFreteGratis) {
                System.out.println("Frete (" + estado + "):      R$ 0,00 (Frete Grátis aplicado!)");
            } else {
                System.out.printf("Frete (%s):      R$ %.2f\n", estado, valorFrete);
            }
            
            System.out.println("------------------------");
            System.out.printf("Total final:    R$ %.2f\n", totalFinal);
        }

        sc.close();
    }
}