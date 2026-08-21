import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {
        // Define o Scanner para ler números com o padrão brasileiro (vírgula)
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a primeira nota (0 a 10): ");
        double nota1 = sc.nextDouble();

        System.out.print("Digite a segunda nota (0 a 10): ");
        double nota2 = sc.nextDouble();

        if (nota1 >= 0 && nota1 <= 10 && nota2 >= 0 && nota2 <= 10) {
            double media = (nota1 + nota2) / 2;

            // Locale.of("pt", "BR") garante a exibição com vírgula
            // %.1f define apenas 1 casa decimal após a vírgula
            System.out.println("Média: " + media);

            if (media >= 7) {
                System.out.println("Situação: Aprovado");
            } else if (media >= 5) {
                System.out.println("Situação: Recuperação");
            } else {
                System.out.println("Situação: Reprovado");
            }
        } else {
            System.out.println("Nota inválida!");
            }

        sc.close();
    }
