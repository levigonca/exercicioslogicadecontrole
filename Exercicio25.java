import java.util.*;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double totalInvestido = 0.0;
        double totalJuros = 0.0;

        while (true) {
            System.out.print("Código do cliente (<=0 para encerrar): ");
            int codigo = sc.nextInt();
            if (codigo <= 0) break;

            System.out.print("Tipo de investimento (P= Poupança, L=Plus, R=Renda Fixa): ");
            char tipo = sc.next().toUpperCase().charAt(0);
            System.out.print("Valor investido: R$ ");
            double valor = sc.nextDouble();

            double taxa = 0.0;
            if (tipo == 'P') taxa = 0.015; // 1.5%
            else if (tipo == 'L') taxa = 0.02; // 2%
            else if (tipo == 'R') taxa = 0.04; // 4%
            else {
                System.out.println("Tipo inválido. Considerando taxa 0.");
            }

            double rendimento = valor * taxa;
            System.out.printf("Rendimento mensal: R$ %.2f%n", rendimento);

            totalInvestido += valor;
            totalJuros += rendimento;
        }

        System.out.printf("Total investido: R$ %.2f%n", totalInvestido);
        System.out.printf("Total de juros pagos (mensal): R$ %.2f%n", totalJuros);
        sc.close();
    }
}
