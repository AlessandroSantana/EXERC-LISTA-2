import java.util.Scanner;

public class ValidacaodeUsuarioeSenha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.println("Digite o usuário: ");
        String usuarioDigitado = sc.nextLine();

        System.out.println("Digite a senha: ");
        String senhaDigitada = sc.nextLine();

        // Validação separada
        boolean usuarioCorreto = usuarioDigitado.equals("admin");
        boolean senhaCorreta = senhaDigitada.equals("java123");

        if (!usuarioCorreto) {
            System.out.println("Usuário incorreto.");
        }

        if (!senhaCorreta) {
            System.out.println("Senha incorreta.");
        }

        // Verificação final de acesso
        if (usuarioCorreto && senhaCorreta) {
            System.out.println("Acesso permitido!");
        } else {
            System.out.println("Acesso negado.");
        }

         }
}
