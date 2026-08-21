import java.util.Scanner;

public class AutorizacaoBrinquedo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a idade da pessoa: ");
        int idade = sc.nextInt();

        System.out.print("Digite a altura da pessoa (em metros, ex: 1,55): ");
        double altura = sc.nextDouble();

        // Valores mínimos exigidos
        int idadeMinima = 12;
        double alturaMinima = 1.50;

        // Verificação das condições
        boolean idadeValida = idade >= idadeMinima;
        boolean alturaValida = altura >= alturaMinima;

        // 1. Caso de Sucesso: Atende a ambos os requisitos
        if (idadeValida && alturaValida) {
            System.out.println("\nAcesso PERMITIDO! Divirta-se no brinquedo.");
        } 
        // 2. Casos de Falha: Pelo menos um requisito não foi atendido
        else {
            System.out.println("\nAcesso NEGADO. Motivo(s):");

            if (!idadeValida) {
                System.out.printf(" - Idade insuficiente. A idade atual é %d anos, mas o mínimo exigido é %d anos.\n", idade, idadeMinima);
            }
            if (!alturaValida) {
                System.out.printf(" - Altura insuficiente. A altura atual é %.2f m, mas o mínimo exigido é %.2f m.\n", altura, alturaMinima);
            }
        }

        sc.close();
    }
}
