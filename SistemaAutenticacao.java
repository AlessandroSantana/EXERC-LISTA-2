import java.util.Scanner;

public class SistemaAutenticacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o usuário: ");
        String usuarioDigitado = sc.nextLine().trim();

        System.out.print("Digite a senha: ");
        String senhaDigitada = sc.nextLine().trim();

        System.out.print("Digite o código de perfil (1, 2 ou 3): ");
        int codigoPerfil = sc.nextInt();

        System.out.println("\n--- STATUS DA AUTENTICAÇÃO ---");

        // 1. Validação do Usuário
        if (!usuarioDigitado.equals("admin")) {
            System.out.println("Acesso negado: Usuário incorreto.");
        } 
        // 2. Validação da Senha (só executa se o usuário estiver correto)
        else if (!senhaDigitada.equals("1234")) {
            System.out.println("Acesso negado: Senha incorreta.");
        } 
        // 3. Validação do Perfil (só executa se usuário e senha estiverem corretos)
        else {
            String nomePerfil = "";
            boolean perfilValido = true;

            switch (codigoPerfil) {
                case 1:
                    nomePerfil = "Administrador";
                    break;
                case 2:
                    nomePerfil = "Operador";
                    break;
                case 3:
                    nomePerfil = "Consulta";
                    break;
                default:
                    perfilValido = false;
                    break;
            }

            if (perfilValido) {
                System.out.println("Autenticação bem-sucedida!");
                System.out.println("Nível de acesso liberado: " + nomePerfil);
            } else {
                System.out.println("Erro: Código de perfil inválido! Acesso retido.");
            }
        }

        sc.close();
    }
}