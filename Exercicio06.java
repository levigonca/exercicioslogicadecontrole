import java.util.*;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalVista = 0, totalPrazo = 0;

        for (int i = 1; i <= 15; i++) {
            System.out.print("Código da transação (V/P): ");
            char tipo = sc.next().toUpperCase().charAt(0);
            System.out.print("Valor da transação: ");
            double valor = sc.nextDouble();

            if (tipo == 'V') totalVista += valor;
            else if (tipo == 'P') totalPrazo += valor;
        }

        double total = totalVista + totalPrazo;
        double primeiraParcela = totalPrazo / 3;

        System.out.printf("Total à vista: R$ %.2f%n", totalVista);
        System.out.printf("Total a prazo: R$ %.2f%n", totalPrazo);
        System.out.printf("Total geral: R$ %.2f%n", total);
        System.out.printf("Primeira prestação a prazo: R$ %.2f%n", primeiraParcela);
        sc.close();
    }
}
