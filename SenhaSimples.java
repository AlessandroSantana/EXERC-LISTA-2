import java.util.Scanner;

public class SenhaSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();

        if (senha.equals("4321")) {
            System.out.println("Senha correta.");
        } else {
            System.out.println("Senha incorreta.");
        }

        sc.close();
    }
}
