import java.util.Scanner;

public class ComparaçãoEntreDoisValores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        int valor1 = sc.nextInt();

        System.out.print("Digite o segundo valor: ");
        int valor2 = sc.nextInt();

        if (valor1 > valor2) {
            System.out.println("O primeiro valor é maior.");
        } else if (valor1 < valor2) {
            System.out.println("O segundo valor é maior.");
        } else {
            System.out.println("Os valores são iguais.");
        }

        sc.close();
    }
}
