import java.util.Scanner;

public class NotaSuficiente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota: ");
        float nota = sc.nextFloat();

        if (nota >= 7.0) {
            System.out.println("O aluno tem nota suficiente.");
        } else {
            System.out.println("O aluno não tem nota suficiente.");
        }

        sc.close();
    }
}
