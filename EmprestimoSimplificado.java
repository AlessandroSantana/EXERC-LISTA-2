import java.util.Scanner;

public class EmprestimoSimplificado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o salário mensal (R$): ");
        double salario = sc.nextDouble();

        System.out.print("Digite o valor solicitado do empréstimo (R$): ");
        double valorSolicitado = sc.nextDouble();

        System.out.print("Digite a quantidade de parcelas: ");
        int parcelas = sc.nextInt();

        // 1. Validação de dados de entrada
        if (salario <= 0 || valorSolicitado <= 0 || parcelas <= 0) {
            System.out.println("Erro: Nenhum valor pode ser zero ou negativo. Programa encerrado.");
        } else {
            // 2. Cálculos iniciais
            double valorParcela = valorSolicitado / parcelas;
            double limiteParcela = salario * 0.30;
            double limiteEmprestimoTotal = salario * 10;

            boolean parcelaAprovada = valorParcela <= limiteParcela;
            boolean totalAprovado = valorSolicitado <= limiteEmprestimoTotal;

            System.out.printf("\nValor calculado da parcela: R$ %.2f\n", valorParcela);

            // 3. Verificação das condições de aprovação
            if (parcelaAprovada && totalAprovado) {
                System.out.println("Status: Empréstimo APROVADO!");
            } else {
                System.out.println("Status: Empréstimo REPROVADO.");
                System.out.println("Motivo(s) da reprovação:");

                if (!parcelaAprovada) {
                    System.out.printf(" - O valor da parcela (R$ %.2f) ultrapassa 30%% do salário (Limite: R$ %.2f).\n", valorParcela, limiteParcela);
                }
                if (!totalAprovado) {
                    System.out.printf(" - O valor solicitado (R$ %.2f) ultrapassa 10 vezes o salário (Limite: R$ %.2f).\n", valorSolicitado, limiteEmprestimoTotal);
                }
            }
        }

        sc.close();
    }
}
