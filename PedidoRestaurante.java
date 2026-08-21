import java.util.Scanner;

public class PedidoRestaurante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada do prato
        System.out.println("--- CARDÁPIO ---");
        System.out.println("1 — Hambúrguer — R$ 25");
        System.out.println("2 — Pizza — R$ 40");
        System.out.println("3 — Salada — R$ 20");
        System.out.print("Digite o código do prato desejado: ");
        int codigo = sc.nextInt();

        System.out.print("Digite a quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Possui cupom de desconto? (S/N): ");
        String possuiCupom = sc.nextLine();

        // 1. Definição de variáveis de controle
        double precoUnitario = 0.0;
        String nomePrato = "";
        boolean codigoValido = true;
        boolean quantidadeValida = quantidade > 0;
        boolean cupomValido = possuiCupom.equals("S") || possuiCupom.equals("N");

        // 2. Mapeamento do prato selecionado
        switch (codigo) {
            case 1:
                nomePrato = "Hambúrguer";
                precoUnitario = 25.00;
                break;
            case 2:
                nomePrato = "Pizza";
                precoUnitario = 40.00;
                break;
            case 3:
                nomePrato = "Salada";
                precoUnitario = 20.00;
                break;
            default:
                codigoValido = false;
                break;
        }

        // 3. Validação rigorosa das entradas com mensagens adequadas
        if (!codigoValido) {
            System.out.println("Erro: Código de prato inválido! Escolha uma opção de 1 a 3.");
        } else if (!quantidadeValida) {
            System.out.println("Erro: A quantidade deve ser maior do que zero.");
        } else if (!cupomValido) {
            System.out.println("Erro: Resposta do cupom inválida! Digite apenas 'S' ou 'N'.");
        } else {
            // 4. Processamento dos cálculos financeiros
            double subtotal = precoUnitario * quantidade;
            double desconto = 0.0;

            // Aplicação da regra do cupom condicional
            if (possuiCupom.equals("S") && subtotal >= 50.00) {
                desconto = subtotal * 0.10; // 10% de desconto
            }

            double totalFinal = subtotal - desconto;

            // 5. Exibição do resumo do pedido
            System.out.println("\n--- RESUMO DO PEDIDO ---");
            System.out.printf("Item selecionado:   %s (x%d)\n", nomePrato, quantidade);
            System.out.printf("Subtotal:           R$ %.2f\n", subtotal);
            System.out.printf("Desconto aplicado:  R$ %.2f\n", desconto);
            System.out.println("-------------------------");
            System.out.printf("Total a pagar:      R$ %.2f\n", totalFinal);

            // Aviso educativo caso o cupom tenha sido frustrado pelo valor baixo
            if (possuiCupom.equals("S") && subtotal < 50.00) {
                System.out.printf("Nota: O cupom não foi aplicado. Faltaram R$ %.2f em consumo para ativar o desconto.\n", (50.00 - subtotal));
            }
        }

        sc.close();
    }
}
