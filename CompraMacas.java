import java.util.Scanner;

public class CompraMacas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a quantidade de maçãs compradas: ");
        int quantidade = sc.nextInt();

        System.out.print("Digite o valor em dinheiro entregue pelo cliente (R$): ");
        double valorPago = sc.nextDouble();

        // 1. Validação dos dados de entrada
        if (quantidade < 0 || valorPago < 0) {
            System.out.println("Erro: Quantidades e valores em dinheiro não podem ser negativos!");
        } else {
            // 2. Definição do preço unitário com base na quantidade
            double precoUnitario;
            if (quantidade < 12) {
                precoUnitario = 1.50;
            } else {
                precoUnitario = 1.30;
            }

            // 3. Cálculo do valor total da compra
            double valorTotal = quantidade * precoUnitario;

            System.out.println("\n--- RESUMO DA COMPRA ---");
            System.out.println("Quantidade de maçãs: " + quantidade);
            System.out.printf("Preço por unidade: R$ %.2f\n", precoUnitario);
            System.out.printf("Total da compra: R$ %.2f\n", valorTotal);
            System.out.printf("Valor entregue: R$ %.2f\n", valorPago);
            System.out.println("------------------------");

            // 4. Verificação do pagamento e cálculo do troco ou falta
            if (valorPago >= valorTotal) {
                double troco = valorPago - valorTotal;
                System.out.printf("Pagamento suficiente! Seu troco é: R$ %.2f\n", troco);
            } else {
                double falta = valorTotal - valorPago;
                System.out.printf("Pagamento insuficiente. Ainda falta pagar: R$ %.2f\n", falta);
            }
        }

        sc.close();
    }
}
