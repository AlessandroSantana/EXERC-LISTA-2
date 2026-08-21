import java.util.Scanner;

public class MaiorIdade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        float idade = sc.nextFloat();

        if (idade >= 18) {
            System.out.println("A pessoa é maior de idade.");
        } else {
            System.out.println("A pessoa não é maior de idade.");
        }

        sc.close();
    }
}
