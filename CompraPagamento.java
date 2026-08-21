import java.util.Scanner;

public class CompraPagamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor da compra (R$): ");
        double valorCompra = sc.nextDouble();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite a forma de pagamento (PIX / DINHEIRO / CARTAO): ");
        String formaPagamento = sc.nextLine().toUpperCase().trim(); // Padroniza a entrada

        // 1. Validação do valor da compra
        if (valorCompra <= 0) {
            System.out.println("Erro: O valor da compra deve ser maior que zero.");
        } else {
            double desconto = 0.0;
            double taxa = 0.0;
            boolean pagamentoValido = true;

            // 2. Aplicação das regras por forma de pagamento
            switch (formaPagamento) {
                case "PIX":
                    desconto = valorCompra * 0.10; // 10% de desconto
                    break;
                case "DINHEIRO":
                    desconto = valorCompra * 0.05; // 5% de desconto
                    break;
                case "CARTAO":
                    // Sem desconto. Verifica se há taxa para valores altos
                    if (valorCompra > 1000.00) {
                        taxa = valorCompra * 0.02; // 2% de taxa
                    }
                    break;
                default:
                    pagamentoValido = false;
                    break;
            }

            // 3. Exibição dos resultados ou mensagem de erro
            if (!pagamentoValido) {
                System.out.println("Erro: Forma de pagamento inválida! Escolha PIX, DINHEIRO ou CARTAO.");
            } else {
                double valorFinal = valorCompra - desconto + taxa;

                System.out.println("\n--- DETALHES DO PAGAMENTO ---");
                System.out.printf("Valor original da compra: R$ %.2f\n", valorCompra);
                System.out.println("Forma de pagamento:       " + formaPagamento);
                System.out.printf("Desconto aplicado:        R$ %.2f\n", desconto);
                System.out.printf("Taxa aplicada:            R$ %.2f\n", taxa);
                System.out.println("--------------------------------");
                System.out.printf("Valor final a pagar:      R$ %.2f\n", valorFinal);
            }
        }

        sc.close();
    }
}
