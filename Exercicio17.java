import java.util.*;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont4 = 0, cont5 = 0, cont7 = 0, cont12 = 0, total = 0;

        while (true) {
            System.out.print("Informe canal (4,5,7,12) ou 0 para terminar: ");
            int canal = sc.nextInt();
            if (canal == 0) break;
            if (canal == 4) cont4++;
            else if (canal == 5) cont5++;
            else if (canal == 7) cont7++;
            else if (canal == 12) cont12++;
            else System.out.println("Canal inválido (ignorando).");
            total++;
        }

        if (total == 0) {
            System.out.println("Nenhuma audiência registrada.");
        } else {
            System.out.println("Audiência por canal:");
            System.out.println("Canal 4: " + cont4 + " (" + String.format("%.2f%%", cont4*100.0/total) + ")");
            System.out.println("Canal 5: " + cont5 + " (" + String.format("%.2f%%", cont5*100.0/total) + ")");
            System.out.println("Canal 7: " + cont7 + " (" + String.format("%.2f%%", cont7*100.0/total) + ")");
            System.out.println("Canal 12: " + cont12 + " (" + String.format("%.2f%%", cont12*100.0/total) + ")");
        }
        sc.close();
    }
}
