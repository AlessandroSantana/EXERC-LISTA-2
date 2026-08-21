import java.util.Scanner;

public class EntregaPedido {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor do pedido (R$): ");
        double valorPedido = sc.nextDouble();

        System.out.print("Digite a distância da entrega (em km): ");
        double distancia = sc.nextDouble();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite o tipo de cliente (COMUM / PREMIUM): ");
        String tipoCliente = sc.nextLine();

        // 1. Validação de dados de entrada
        if (valorPedido <= 0 || distancia < 0) {
            System.out.println("Erro: O valor do pedido deve ser maior que zero e a distância não pode ser negativa.");
        } else if (!tipoCliente.equals("COMUM") && !tipoCliente.equals("PREMIUM")) {
            System.out.println("Erro: Tipo de cliente inválido! Escolha COMUM ou PREMIUM.");
        } else {
            double freteBase = 0.0;

            // 2. Definição do frete-base por distância
            if (distancia <= 5.0) {
                freteBase = 8.00;
            } else if (distancia <= 15.0) {
                freteBase = 15.00;
            } else {
                freteBase = 25.00;
            }

            // 3. Verificação da regra de frete grátis
            double freteFinal = freteBase;
            boolean ganhouFreteGratis = false;

            if (tipoCliente.equals("PREMIUM") && valorPedido >= 100.00) {
                freteFinal = 0.00;
                ganhouFreteGratis = true;
            } else if (tipoCliente.equals("COMUM") && valorPedido >= 200.00) {
                freteFinal = 0.00;
                ganhouFreteGratis = true;
            }

            // 4. Cálculo do valor total
            double valorTotal = valorPedido + freteFinal;

            // 5. Exibição do resumo da entrega
            System.out.println("\n--- DETALHES DA ENTREGA ---");
            System.out.printf("Valor do pedido:     R$ %.2f\n", valorPedido);
            System.out.printf("Distância informada: %.1f km\n", distancia);
            System.out.println("Tipo de cliente:     " + tipoCliente);
            
            if (ganhouFreteGratis) {
                System.out.println("Valor do frete:      R$ 0,00 (Frete Grátis aplicado!)");
            } else {
                System.out.printf("Valor do frete:      R$ %.2f\n", freteFinal);
            }
            
            System.out.println("---------------------------");
            System.out.printf("Valor total a pagar: R$ %.2f\n", valorTotal);
        }

        sc.close();
    }
}