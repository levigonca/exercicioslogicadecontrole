import java.util.*;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 15;

        double soma1a10 = 0; int c1 = 0;
        double soma11a20 = 0; int c2 = 0;
        double soma21a30 = 0; int c3 = 0;
        double soma31mais = 0; int c4 = 0;

        for (int i = 1; i <= total; i++) {
            System.out.print("Pessoa " + i + " - Idade: ");
            int idade = sc.nextInt();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();

            if (idade >= 1 && idade <= 10) { soma1a10 += peso; c1++; }
            else if (idade >= 11 && idade <= 20) { soma11a20 += peso; c2++; }
            else if (idade >= 21 && idade <= 30) { soma21a30 += peso; c3++; }
            else if (idade >= 31) { soma31mais += peso; c4++; }
        }

        System.out.printf("Média peso 1-10 anos: %.2f kg%n", (c1>0? soma1a10/c1 : 0.0));
        System.out.printf("Média peso 11-20 anos: %.2f kg%n", (c2>0? soma11a20/c2 : 0.0));
        System.out.printf("Média peso 21-30 anos: %.2f kg%n", (c3>0? soma21a30/c3 : 0.0));
        System.out.printf("Média peso acima de 31 anos: %.2f kg%n", (c4>0? soma31mais/c4 : 0.0));
        sc.close();
    }
}
