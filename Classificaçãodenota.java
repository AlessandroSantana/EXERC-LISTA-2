import java.util.Scanner;

public class Classificaçãodenota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota: ");
        double nota = sc.nextDouble();

        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida.");
        } else if (nota < 6) {
            System.out.println("Insuficiente.");
        } else if (nota >= 6) {
            System.out.println("Suficiente.");
        } else if (nota >= 7) {
            System.out.println("bom.");
        } else if (nota >= 9) { 
            System.out.println("excelente.");
        } else if (nota == 10) {
            System.out.println("perfeito.");
        }
        sc.close();
    }
}
