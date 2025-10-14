import java.util.*;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mais50 = 0, entre10e20 = 0, menos40 = 0;
        double somaAlturas = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Altura (m): ");
            double altura = sc.nextDouble();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();

            if (idade > 50) mais50++;
            if (idade >= 10 && idade <= 20) {
                entre10e20++;
                somaAlturas += altura;
            }
            if (peso < 40) menos40++;
        }

        double mediaAlturas = (entre10e20 > 0) ? somaAlturas / entre10e20 : 0;
        double percMenos40 = menos40 * 100.0 / 5;

        System.out.println("Mais de 50 anos: " + mais50);
        System.out.printf("Média de altura (10 a 20 anos): %.2f m%n", mediaAlturas);
        System.out.printf("%% com peso < 40 kg: %.2f%%%n", percMenos40);
        sc.close();
    }
}
