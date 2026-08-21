import java.util.Scanner;

public class AnaliseAprovacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a primeira nota (0 a 10): ");
        double nota1 = sc.nextDouble();

        System.out.print("Digite a segunda nota (0 a 10): ");
        double nota2 = sc.nextDouble();

        System.out.print("Digite o percentual de frequência (0 a 100): ");
        double frequencia = sc.nextDouble();

        // 1. Validação dos limites das entradas
        boolean notasValidas = (nota1 >= 0 && nota1 <= 10) && (nota2 >= 0 && nota2 <= 10);
        boolean frequenciaValida = (frequencia >= 0 && frequencia <= 100);

        if (!notasValidas || !frequenciaValida) {
            System.out.println("Erro: Valores inválidos detectados. As notas devem ser de 0 a 10 e a frequência de 0 a 100.");
        } else {
            // 2. Cálculo da média aritmética
            double media = (nota1 + nota2) / 2;
            
            System.out.println("\n--- BOLETIM ESCOLAR ---");
            System.out.printf("Média final: %.1f\n", media);
            System.out.printf("Frequência:  %.1f%%\n", frequencia);
            System.out.println("-----------------------");

            // 3. Verificação das regras de negócio
            if (frequencia < 75.0) {
                System.out.println("Status: Reprovado por frequência.");
            } else {
                // Frequência suficiente, avalia a média
                if (media >= 7.0) {
                    System.out.println("Status: Aprovado!");
                } else if (media >= 5.0) {
                    System.out.println("Status: Recuperação.");
                } else {
                    System.out.println("Status: Reprovado por nota.");
                }
            }
        }

        sc.close();
    }
}
