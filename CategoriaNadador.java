import java.util.Scanner;

public class CategoriaNadador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a idade do nadador: ");
        int idade = sc.nextInt();

        // 1. Validação da idade
        if (idade < 0) {
            System.out.println("Erro: Idades negativas são inválidas!");
        } else {
            String categoria = "";

            // 2. Classificação da categoria
            if (idade <= 8) {
                categoria = "Mirim";
            } else if (idade <= 13) {
                categoria = "Infantil";
            } else if (idade <= 17) {
                categoria = "Juvenil";
            } else {
                categoria = "Adulto";
            }

            // 3. Verificação de autorização para a prova (Mínimo 14 anos)
            boolean podeParticipar = idade >= 14;

            // Exibição dos resultados
            System.out.println("\n--- FENABRA / RELATÓRIO DO ATLETA ---");
            System.out.println("Idade informada: " + idade + " anos");
            System.out.println("Categoria: " + categoria);
            
            if (podeParticipar) {
                System.out.println("Status da Prova: AUTORIZADO a participar da prova.");
            } else {
                System.out.println("Status da Prova: NÃO AUTORIZADO. Esta prova exige idade mínima de 14 anos.");
            }
        }

        sc.close();
    }
}