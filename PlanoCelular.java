import java.util.Scanner;

public class PlanoCelular {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite os minutos utilizados no mês: ");
        int minutos = sc.nextInt();

        System.out.print("Digite os gigabytes (GB) de internet utilizados: ");
        double gigabytes = sc.nextDouble();

        // 1. Validação de dados de entrada
        if (minutos < 0 || gigabytes < 0) {
            System.out.println("Erro: Minutos e gigabytes não podem ser valores negativos.");
        } else {
            // Constantes do plano básico
            double valorFranquia = 50.00;
            int limiteMinutos = 100;
            double limiteGb = 10.0;
            
            double custoMinutoExcedente = 0.50;
            double custoGbExcedente = 5.00;

            // 2. Cálculo do excedente de voz
            int minutosExcedentes = 0;
            double valorExcedenteVoz = 0;
            
            if (minutos > limiteMinutos) {
                minutosExcedentes = minutos - limiteMinutos;
                valorExcedenteVoz = minutosExcedentes * custoMinutoExcedente;
            }

            // 3. Cálculo do excedente de internet
            double gbExcedentes = 0;
            double valorExcedenteInternet = 0;
            
            if (gigabytes > limiteGb) {
                gbExcedentes = gigabytes - limiteGb;
                valorExcedenteInternet = gbExcedentes * custoGbExcedente;
            }

            // 4. Cálculo do valor total da fatura
            double valorTotalFatura = valorFranquia + valorExcedenteVoz + valorExcedenteInternet;

            // Exibição do extrato detalhado
            System.out.println("\n--- EXTRATO DETALHADO DA FATURA ---");
            System.out.printf("Valor da assinatura mensal: R$ %.2f\n", valorFranquia);
            
            System.out.printf("Minutos excedentes: %d min (Custo: R$ %.2f)\n", 
                              minutosExcedentes, valorExcedenteVoz);
            
            System.out.printf("Internet excedente: %.2f GB (Custo: R$ %.2f)\n", 
                              gbExcedentes, valorExcedenteInternet);
                              
            System.out.println("-----------------------------------");
            System.out.printf("Valor total a pagar: R$ %.2f\n", valorTotalFatura);
        }

        sc.close();
    }
}