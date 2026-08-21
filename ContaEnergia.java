import java.util.Scanner;

public class ContaEnergia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o consumo mensal (kWh): ");
        double consumo = sc.nextDouble();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite o tipo de imóvel (R - Residencial / C - Comercial): ");
        String tipoImovel = sc.nextLine();

        // 1. Validação de dados de entrada
        if (consumo < 0) {
            System.out.println("Erro: O consumo de energia não pode ser negativo.");
        } else if (!tipoImovel.equals("R") && !tipoImovel.equals("C")) {
            System.out.println("Erro: Tipo de imóvel inválido! Utilize 'R' ou 'C'.");
        } else {
            double tarifaPorKwh = 0.0;
            String nomeTipo = "";

            // 2. Definição da tarifa de acordo com o tipo e faixa de consumo
            if (tipoImovel.equals("R")) {
                nomeTipo = "Residencial";
                if (consumo <= 100) {
                    tarifaPorKwh = 0.60;
                } else {
                    tarifaPorKwh = 0.75;
                }
            } else { // Tipo "C" (Comercial) garantido pelo else if anterior
                nomeTipo = "Comercial";
                if (consumo <= 200) {
                    tarifaPorKwh = 0.80;
                } else {
                    tarifaPorKwh = 0.95;
                }
            }

            // 3. Cálculo do valor baseado no consumo real
            double valorCalculado = consumo * tarifaPorKwh;
            double valorFinal = valorCalculado;
            boolean cobrouTarifaMinima = false;

            // 4. Aplicação da regra de tarifa mínima
            if (valorCalculado < 30.00) {
                valorFinal = 30.00;
                cobrouTarifaMinima = true;
            }

            // 5. Exibição da fatura detalhada
            System.out.println("\n--- FATURA DE ENERGIA ELÉTRICA ---");
            System.out.println("Tipo de imóvel:    " + nomeTipo);
            System.out.printf("Consumo registrado: %.2f kWh\n", consumo);
            System.out.printf("Tarifa aplicada:   R$ %.2f por kWh\n", tarifaPorKwh);
            System.out.printf("Valor calculado:   R$ %.2f\n", valorCalculado);
            System.out.println("----------------------------------");
            
            if (cobrouTarifaMinima) {
                System.out.println("Nota: Aplicada tarifa mínima regulamentar.");
            }
            
            System.out.printf("Valor final da conta: R$ %.2f\n", valorFinal);
        }

        sc.close();
    }
}
