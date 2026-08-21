import java.util.Scanner;

public class TarifaEstacionamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o tempo total de permanência (em minutos): ");
        int minutos = sc.nextInt();

        // 1. Validação de dados de entrada
        if (minutos < 0) {
            System.out.println("Erro: O tempo de permanência não pode ser negativo.");
        } else {
            double valorTotal = 0.0;
            String detalheTarifa = "";

            // 2. Aplicação das regras de tarifação
            if (minutos <= 15) {
                valorTotal = 0.00;
                detalheTarifa = "Cortesia (Até 15 minutos)";
            } else if (minutos <= 60) {
                valorTotal = 5.00;
                detalheTarifa = "Tarifa Fixa (16 a 60 minutos)";
            } else if (minutos <= 180) {
                valorTotal = 10.00;
                detalheTarifa = "Tarifa Fixa (61 a 180 minutes)";
            } else {
                // Acima de 180 minutos: R$ 10 base + R$ 2 por hora adicional
                int minutosExcedentes = minutos - 180;
                int horasAdicionais = minutosExcedentes / 60; // Múltiplos de 60
                
                valorTotal = 10.00 + (horasAdicionais * 2.00);
                detalheTarifa = String.format("Tarifa Base (R$ 10) + %d hora(s) adicional(ais)", horasAdicionais);
            }

            // 3. Exibição do recibo
            System.out.println("\n--- RECIBO DE ESTACIONAMENTO ---");
            System.out.println("Tempo permanecido:  " + minutos + " minutos");
            System.out.println("Enquadramento:     " + detalheTarifa);
            System.out.println("--------------------------------");
            System.out.printf("Valor total a pagar: R$ %.2f\n", valorTotal);
        }

        sc.close();
    }
}
