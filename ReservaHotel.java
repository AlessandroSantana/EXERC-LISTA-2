import java.util.Scanner;

public class ReservaHotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a quantidade de diárias: ");
        int diarias = sc.nextInt();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Digite o tipo de quarto (SIMPLES / LUXO): ");
        String tipoQuarto = sc.nextLine().toUpperCase().trim();

        System.out.print("É alta temporada? (S / N): ");
        String altaTemporada = sc.nextLine().toUpperCase().trim();

        // 1. Validação dos dados de entrada
        boolean diariasValidas = diarias > 0;
        boolean quartoValido = tipoQuarto.equals("SIMPLES") || tipoQuarto.equals("LUXO");
        boolean temporadaValida = altaTemporada.equals("S") || altaTemporada.equals("N");

        if (!diariasValidas) {
            System.out.println("Erro: A quantidade de diárias deve ser maior que zero.");
        } else if (!quartoValido) {
            System.out.println("Erro: Tipo de quarto inválido! Escolha SIMPLES ou LUXO.");
        } else if (!temporadaValida) {
            System.out.println("Erro: Opção de temporada inválida! Responda apenas com 'S' ou 'N'.");
        } else {
            // 2. Definição do valor base da diária
            double precoDiariaBase = 0.0;
            if (tipoQuarto.equals("SIMPLES")) {
                precoDiariaBase = 180.00;
            } else {
                precoDiariaBase = 350.00;
            }

            // 3. Aplicação do acréscimo de alta temporada
            double acrescimoTemporada = 0.0;
            if (altaTemporada.equals("S")) {
                acrescimoTemporada = precoDiariaBase * 0.20; // 20%
            }
            
            double precoDiariaAtualizado = precoDiariaBase + acrescimoTemporada;
            double subtotalBruto = precoDiariaAtualizado * diarias;

            // 4. Aplicação do desconto para estadias longas (7 ou mais diárias)
            double descontoLongaEstadia = 0.0;
            if (diarias >= 7) {
                descontoLongaEstadia = subtotalBruto * 0.10; // 10%
            }

            double valorTotalFinal = subtotalBruto - descontoLongaEstadia;

            // 5. Exibição do extrato da reserva
            System.out.println("\n--- EXTRATO DA RESERVA DE HOTEL ---");
            System.out.println("Tipo de acomodação:  " + tipoQuarto);
            System.out.println("Total de diárias:    " + diarias);
            System.out.printf("Preço base diária:   R$ %.2f\n", precoDiariaBase);
            System.out.printf("Acréscimo temporada: R$ %.2f por diária\n", acrescimoTemporada);
            System.out.printf("Subtotal bruto:      R$ %.2f\n", subtotalBruto);
            System.out.printf("Desconto aplicado:   R$ %.2f\n", descontoLongaEstadia);
            System.out.println("------------------------------------");
            System.out.printf("Valor total final:   R$ %.2f\n", valorTotalFinal);
        }

        sc.close();
    }
}
