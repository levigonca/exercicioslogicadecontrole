import java.util.*;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        boolean algum = false;

        while (true) {
            System.out.print("Digite um inteiro positivo (0 para encerrar): ");
            int v = sc.nextInt();
            if (v == 0) break;
            if (v < 0) continue; // ignora negativos
            if (!algum) {
                maior = menor = v;
                algum = true;
            } else {
                if (v > maior) maior = v;
                if (v < menor) menor = v;
            }
        }

        if (algum) {
            System.out.println("Maior: " + maior);
            System.out.println("Menor: " + menor);
        } else {
            System.out.println("Nenhum valor positivo informado.");
        }
        sc.close();
    }
}
