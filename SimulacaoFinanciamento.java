import java.util.Scanner;

public class SimulacaoFinanciamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o salário mensal (R$): ");
        double salario = sc.nextDouble();

        System.out.print("Digite o valor total do bem (R$): ");
        double valorBem = sc.nextDouble();

        System.out.print("Digite o valor da entrada (R$): ");
        double valorEntrada = sc.nextDouble();

        System.out.print("Digite a quantidade de parcelas: ");
        int parcelas = sc.nextInt();

        // 1. Regra 1: Validação dos dados de entrada
        boolean entradasPositivas = salario > 0 && valorBem > 0 && valorEntrada >= 0 && parcelas > 0;
        boolean entradaValida = valorEntrada <= valorBem;

        if (!entradasPositivas) {
            System.out.println("Erro: Salário, valor do bem e parcelas devem ser positivos. A entrada não pode ser negativa.");
        } else if (!entradaValida) {
            System.out.println("Erro: O valor da entrada não pode ser maior do que o valor total do bem.");
        } else {
            // 2. Regra 2: Cálculo do valor financiado
            double valorFinanciado = valorBem - valorEntrada;

            // 3. Regra 3: Cálculo da parcela sem juros
            double valorParcela = valorFinanciado / parcelas;
            double margemSalario = salario * 0.30;

            // 4. Regra 4: Validação do comprometimento de renda
            boolean aprovadoNota = valorParcela <= margemSalario;

            // 5. Regra 5: Classificação do perfil da entrada
            double entradaMinimaBoa = valorBem * 0.30;
            boolean entradaBoa = valorEntrada >= entradaMinimaBoa;

            // Exibição dos resultados e relatórios
            System.out.println("\n--- RESULTADO DA SIMULAÇÃO ---");
            System.out.printf("Valor Financiado:    R$ %.2f\n", valorFinanciado);
            System.out.printf("Valor da Parcela:    R$ %.2f (Margem disponível: R$ %.2f)\n", valorParcela, margemSalario);
            
            if (entradaBoa) {
                System.out.println("Perfil do aporte:    Boa entrada");
            } else {
                System.out.println("Perfil do aporte:    Entrada baixa");
            }

            System.out.println("--------------------------------");

            // 6. Regra 6: Status de aprovação e avisos de risco cumulativos
            if (aprovadoNota) {
                System.out.println("Status Comercial:   FINANCIAMENTO APROVADO!");
                if (!entradaBoa) {
                    System.out.println("Alerta de Análise:  Aprovação com maior risco.");
                }
            } else {
                System.out.println("Status Comercial:   FINANCIAMENTO REPROVADO.");
                System.out.printf("Motivo: A parcela de R$ %.2f ultrapassa o limite de 30%% do seu salário (R$ %.2f).\n", valorParcela, margemSalario);
            }
        }

        sc.close();
    }
}

