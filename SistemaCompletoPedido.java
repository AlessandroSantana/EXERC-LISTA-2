import java.util.Scanner;

public class SistemaCompletoPedido {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor total dos produtos (R$): ");
        double valorProdutos = sc.nextDouble();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite o tipo de cliente (COMUM / PREMIUM): ");
        String tipoCliente = sc.nextLine();

        System.out.print("Digite o cupom (SEM / DESC10 / DESC20): ");
        String cupom = sc.nextLine();

        System.out.print("Digite a distância de entrega (em km): ");
        double distancia = sc.nextDouble();

        // Regra 1: Validação de dados numéricos positivos
        boolean dadosNumericosValidos = valorProdutos > 0 && distancia >= 0;
        
        // Regra 9: Validação dos tipos textuais
        boolean clienteValido = tipoCliente.equals("COMUM") || tipoCliente.equals("PREMIUM");
        boolean cupomValido = cupom.equals("SEM") || cupom.equals("DESC10") || cupom.equals("DESC20");

        if (!dadosNumericosValidos) {
            System.out.println("Erro: O valor dos produtos deve ser maior que zero e a distância não pode ser negativa.");
        } else if (!clienteValido) {
            System.out.println("Erro: Tipo de cliente inválido! Escolha COMUM ou PREMIUM.");
        } else if (!cupomValido) {
            System.out.println("Erro: Cupom inválido! Escolha SEM, DESC10 ou DESC20.");
        } else {
            
            // Regra 2: Desconto inicial de cliente PREMIUM
            double descontoCliente = 0.0;
            if (tipoCliente.equals("PREMIUM")) {
                descontoCliente = valorProdutos * 0.05; // 5% do valor original
            }

            // Regra 3 e 4: Análise do cupom calculada sobre o valor original e aplicação de limites
            double descontoCupom = 0.0;
            
            if (cupom.equals("DESC10")) {
                if (valorProdutos >= 100.00) {
                    descontoCupom = valorProdutos * 0.10;
                    if (descontoCupom > 20.00) {
                        descontoCupom = 20.00; // Teto do cupom DESC10
                    }
                } else {
                    System.out.println("Aviso: O cupom DESC10 exige um pedido mínimo de R$ 100,00 e não foi aplicado.");
                }
            } else if (cupom.equals("DESC20")) {
                if (valorProdutos >= 300.00) {
                    descontoCupom = valorProdutos * 0.20;
                    if (descontoCupom > 50.00) {
                        descontoCupom = 50.00; // Teto do cupom DESC20
                    }
                } else {
                    System.out.println("Aviso: O cupom DESC20 exige um pedido mínimo de R$ 300,00 e não foi aplicado.");
                }
            }

            // Regra 5: Acumulação dos descontos e cálculo do valor líquido
            double totalDescontos = descontoCliente + descontoCupom;
            double valorAposDescontos = valorProdutos - totalDescontos;

            // Regra 6: Cálculo padrão do frete por quilometragem
            double freteBase = 0.0;
            if (distancia <= 5.0) {
                freteBase = 10.00;
            } else if (distancia <= 15.0) {
                freteBase = 20.00;
            } else {
                freteBase = 35.00;
            }

            // Regra 7: Verificação da elegibilidade para frete grátis pós-descontos
            double freteFinal = freteBase;
            boolean freteGratisAplicado = false;

            if (tipoCliente.equals("PREMIUM") && valorAposDescontos >= 150.00) {
                freteFinal = 0.00;
                freteGratisAplicado = true;
            } else if (tipoCliente.equals("COMUM") && valorAposDescontos >= 300.00) {
                freteFinal = 0.00;
                freteGratisAplicado = true;
            }

            // Cálculo da fatura final
            double valorFinal = valorAposDescontos + freteFinal;

            // Regra 8: Exibição detalhada do extrato
            System.out.println("\n--- EXTRATO DETALHADO DO PEDIDO ---");
            System.out.printf("Valor original dos produtos: R$ %.2f\n", valorProdutos);
            System.out.printf("Desconto de cliente (%s):   R$ %.2f\n", tipoCliente, descontoCliente);
            System.out.printf("Desconto do cupom (%s):     R$ %.2f\n", cupom, descontoCupom);
            System.out.println("------------------------------------");
            System.out.printf("Valor após descontos:        R$ %.2f\n", valorAposDescontos);
            
            if (freteGratisAplicado) {
                System.out.printf("Frete (Distância: %.1f km): R$ 0,00 (Frete Grátis aplicado)\n", distancia);
            } else {
                System.out.printf("Frete (Distância: %.1f km): R$ %.2f\n", distancia, freteFinal);
            }
            
            System.out.println("------------------------------------");
            System.out.printf("VALOR TOTAL FINAL DO PEDIDO: R$ %.2f\n", valorFinal);
        }

        sc.close();
    }
}