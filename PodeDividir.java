import java.util.Scanner;

public class PodeDividir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        float num1 = sc.nextFloat();

        System.out.print("Digite o segundo número: ");
        float num2 = sc.nextFloat();

        if (num2 != 0 && num1 % num2 == 0) {
            System.out.println("O primeiro número pode ser dividido pelo segundo.");
        } else {
            System.out.println("O primeiro número não pode ser dividido pelo segundo.");
        }

        sc.close();
    }
}
