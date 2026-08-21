import java.util.Scanner;

public class LocacaoVeiculo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o tipo de veículo (ECONOMICO / SUV): ");
        String tipoVeiculo = sc.nextLine().toUpperCase().trim();

        System.out.print("Digite a quantidade de dias da locação: ");
        int dias = sc.nextInt();

        System.out.print("Digite a quantidade de quilômetros (km) percorridos: ");
        double kmPercorridos = sc.nextDouble();

        // 1. Validação dos dados de entrada
        boolean veiculoValido = tipoVeiculo.equals("ECONOMICO") || tipoVeiculo.equals("SUV");
        boolean diasValidos = dias > 0;
        boolean kmValido = kmPercorridos >= 0;

        if (!veiculoValido) {
            System.out.println("Erro: Tipo de veículo inválido! Escolha ECONOMICO ou SUV.");
        } else if (!diasValidos) {
            System.out.println("Erro: A quantidade de dias deve ser maior que zero.");
        } else if (!kmValido) {
            System.out.println("Erro: A quantidade de quilômetros não pode ser negativa.");
        } else {
            double valorDiariaUnitario = 0.0;
            double valorKmUnitario = 0.0;

            // 2. Definição dos preços base por tipo de veículo
            if (tipoVeiculo.equals("ECONOMICO")) {
                valorDiariaUnitario = 120.00;
                valorKmUnitario = 0.80;
            } else {
                valorDiariaUnitario = 220.00;
                valorKmUnitario = 1.20;
            }

            // 3. Cálculos iniciais dos componentes
            double totalDiariasBruto = valorDiariaUnitario * dias;
            double totalKmBruto = valorKmUnitario * kmPercorridos;

            // Regra 1: Desconto de 10% sobre as diárias (7 ou mais dias)
            double descontoDiarias = 0.0;
            if (dias >= 7) {
                descontoDiarias = totalDiariasBruto * 0.10;
            }

            // Regra 2: Taxa fixa por alta quilometragem (mais de 1.000 km)
            double taxaKmExcedente = 0.0;
            if (kmPercorridos > 1000.0) {
                taxaKmExcedente = 150.00;
            }

            // Regra 3: Desconto adicional por longa locação com pouca rodagem
            double descontoAdicional = 0.0;
            if (dias >= 7 && kmPercorridos <= 500.0) {
                descontoAdicional = 50.00;
            }

            // 4. Cálculo do valor total final
            double totalFinal = (totalDiariasBruto - descontoDiarias) + totalKmBruto + taxaKmExcedente - descontoAdicional;

            // 5. Exibição do extrato detalhado
            System.out.println("\n--- EXTRATO DE LOCAÇÃO DE VEÍCULO ---");
            System.out.println("Categoria do veículo:      " + tipoVeiculo);
            System.out.printf("Dias contratados:          %d dias (Preço base: R$ %.2f)\n", dias, totalDiariasBruto);
            System.out.printf("Quilometragem rodada:      %.1f km (Preço base: R$ %.2f)\n", kmPercorridos, totalKmBruto);
            System.out.println("-------------------------------------");
            System.out.printf("Desconto de diárias (10%%): - R$ %.2f\n", descontoDiarias);
            System.out.printf("Taxa km excedente (>1000): + R$ %.2f\n", taxaKmExcedente);
            System.out.printf("Desconto adicional combo:  - R$ %.2f\n", descontoAdicional);
            System.out.println("-------------------------------------");
            System.out.printf("VALOR TOTAL FINAL:         R$ %.2f\n", totalFinal);
        }

        sc.close();
    }
}
