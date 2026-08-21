import java.util.Scanner;

public class VerificacaoTriangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o lado A: ");
        double ladoA = sc.nextDouble();

        System.out.print("Digite o lado B: ");
        double ladoB = sc.nextDouble();

        System.out.print("Digite o lado C: ");
        double ladoC = sc.nextDouble();

        // 1. Validação de valores positivos
        if (ladoA <= 0 || ladoB <= 0 || ladoC <= 0) {
            System.out.println("Erro: Os lados devem ser valores maiores que zero.");
        } else {
            // 2. Verificação da condição de existência de um triângulo
            boolean ehTriangulo = (ladoA + ladoB > ladoC) && 
                                  (ladoA + ladoC > ladoB) && 
                                  (ladoB + ladoC > ladoA);

            if (!ehTriangulo) {
                System.out.println("Erro: Os valores informados não podem formar um triângulo.");
            } else {
                String tipo;

                // 3. Classificação do triângulo
                if (ladoA == ladoB && ladoB == ladoC) {
                    tipo = "Equilátero (todos os lados iguais)";
                } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
                    tipo = "Isósceles (dois lados iguais)";
                } else {
                    tipo = "Escaleno (todos os lados diferentes)";
                }

                // Exibição do resultado
                System.out.println("\n--- RESULTADO DA ANÁLISE ---");
                System.out.println("Status: Os lados formam um triângulo válido.");
                System.out.println("Classificação: " + tipo);
            }
        }

        sc.close();
    }
}
