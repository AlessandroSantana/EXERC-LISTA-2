import java.util.Scanner;

public class CalculoCombustivel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o tipo de combustível (G para Gasolina / E para Etanol): ");
        String tipo = scanner.nextLine().toUpperCase(); // Converte para maiúsculo

        System.out.print("Digite a quantidade de litros: ");
        double litros = scanner.nextDouble();

        double precoPorLitro = 0;
        String nomeCombustivel = "";
        boolean tipoValido = true;

        // Definição do preço por tipo
        switch (tipo) {
            case "G":
                precoPorLitro = 6.20;
                nomeCombustivel = "Gasolina";
                break;
            case "E":
                precoPorLitro = 4.10;
                nomeCombustivel = "Etanol";
                break;
            default:
                tipoValido = false;
                break;
        }

        // Validação e cálculo
        if (!tipoValido) {
            System.out.println("Erro: Tipo de combustível inválido!");
        } else {
            double valorTotalBruto = litros * precoPorLitro;
            double desconto = 0;

            // Aplicação do desconto de 5%
            if (litros > 30) {
                desconto = valorTotalBruto * 0.05;
            }

            double valorFinal = valorTotalBruto - desconto;

            // Exibição dos resultados formatados
            System.out.println("\n--- RESUMO DO ABASTECIMENTO ---");
            System.out.println("Combustível: " + nomeCombustivel);
            System.out.printf("Valor antes do desconto: R$ %.2f\n", valorTotalBruto);
            System.out.printf("Desconto aplicado: R$ %.2f\n", desconto);
            System.out.printf("Valor final: R$ %.2f\n", valorFinal);
        }

        scanner.close();
    }
}
        
    

