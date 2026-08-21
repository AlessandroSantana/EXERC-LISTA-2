import java.util.Scanner;

public class AnaliseCredito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a renda mensal (R$): ");
        double renda = sc.nextDouble();

        System.out.print("Digite o valor da parcela desejada (R$): ");
        double valorParcela = sc.nextDouble();

        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();
        sc.nextLine(); // Limpa o buffer do teclado

        System.out.print("Possui dívida em atraso? (S / N): ");
        String possuiDivida = sc.nextLine().toUpperCase().trim();

        // 1. Regra 1: Validação de dados numéricos positivos e resposta da dívida
        boolean dadosNumericosValidos = renda > 0 && valorParcela > 0 && idade > 0;
        boolean respostaDividaValida = possuiDivida.equals("S") || possuiDivida.equals("N");

        if (!dadosNumericosValidos) {
            System.out.println("Erro: A renda, o valor da parcela e a idade devem ser valores estritamente positivos.");
        } else if (!respostaDividaValida) {
            System.out.println("Erro: Resposta para dívida inválida! Utilize apenas 'S' ou 'N'.");
        } else {
            String resultadoFinal = "";
            String motivoPrincipal = "";

            // 2. Regra 2: Bloqueio imediato se houver dívida em atraso
            if (possuiDivida.equals("S")) {
                resultadoFinal = "CRÉDITO NEGADO";
                motivoPrincipal = "O candidato possui restrições financeiras (dívida em atraso).";
            } else {
                // Cálculo do comprometimento de renda atual
                double percentualComprometimento = (valorParcela / renda) * 100;
                
                // Definição do limite padrão e ajuste por idade avançada
                double limiteMaximoPermitido = 35.0;
                
                // Regra 5: Restrição especial para idosos (65 anos ou mais)
                if (idade >= 65) {
                    limiteMaximoPermitido = 20.0;
                }

                // 3. Regra 3 e 5: Classificação financeira com base nos limites dinâmicos
                if (percentualComprometimento > limiteMaximoPermitido) {
                    resultadoFinal = "CRÉDITO NEGADO";
                    if (idade >= 65) {
                        motivoPrincipal = String.format("Para clientes idosos, a parcela não pode ultrapassar 20%% da renda. (Atual: %.1f%%).", percentualComprometimento);
                    } else {
                        motivoPrincipal = String.format("O valor da parcela compromete mais do que o limite máximo de 35%% da renda. (Atual: %.1f%%).", percentualComprometimento);
                    }
                } else if (percentualComprometimento <= 25.0) {
                    resultadoFinal = "CONDIÇÃO FINANCEIRA ADEQUADA";
                    motivoPrincipal = String.format("A parcela compromete apenas %.1f%% da renda, dentro da margem segura.", percentualComprometimento);
                    
                    // Regra 4: Restrição especial para jovens (menos de 21 anos)
                    if (idade < 21) {
                        resultadoFinal = "ANÁLISE ADICIONAL NECESSÁRIA";
                        motivoPrincipal = "Perfil financeiro adequado, porém restrito devido à idade inferior a 21 anos.";
                    }
                } else {
                    // Situação entre 25.01% e 35% para menores de 65 anos
                    resultadoFinal = "CONDIÇÃO FINANCEIRA DE ATENÇÃO";
                    motivoPrincipal = String.format("A parcela compromete %.1f%% da renda. Requer análise de garantias adicionais.", percentualComprometimento);
                }
            }

            // Exibição do parecer da análise
            System.out.println("\n--- PARECER DA ANÁLISE DE CRÉDITO ---");
            System.out.println("RESULTADO FINAL:  " + resultadoFinal);
            System.out.println("MOTIVO PRINCIPAL: " + motivoPrincipal);
            System.out.println("-------------------------------------");
        }

        sc.close();
    }
}

