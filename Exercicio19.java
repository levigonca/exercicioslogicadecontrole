import java.util.*;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contLucroMaior1000 = 0;
        int contLucroMenor200 = 0;
        double lucroTotal = 0.0;

        while (true) {
            System.out.print("Tipo da ação (digite 'F' para finalizar): ");
            String tipo = sc.next().toUpperCase();
            if (tipo.equals("F")) break;
            System.out.print("Preço de compra: ");
            double compra = sc.nextDouble();
            System.out.print("Preço de venda: ");
            double venda = sc.nextDouble();

            double lucro = venda - compra;
            System.out.printf("Lucro por ação (tipo %s): R$ %.2f%n", tipo, lucro);
            if (lucro > 1000.0) contLucroMaior1000++;
            if (lucro < 200.0) contLucroMenor200++;
            lucroTotal += lucro;
        }

        System.out.println("Quantidade com lucro > R$1000: " + contLucroMaior1000);
        System.out.println("Quantidade com lucro < R$200: " + contLucroMenor200);
        System.out.printf("Lucro total: R$ %.2f%n", lucroTotal);
        sc.close();
    }
}
