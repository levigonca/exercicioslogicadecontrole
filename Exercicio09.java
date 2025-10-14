import java.util.*;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int somaIdades = 0, cont = 0, pesoAlturaCond = 0, idade10a30e190 = 0, mais190 = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Peso: ");
            double peso = sc.nextDouble();
            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            somaIdades += idade;
            if (peso > 90 && altura < 1.50) pesoAlturaCond++;
            if (altura > 1.90) {
                mais190++;
                if (idade >= 10 && idade <= 30) idade10a30e190++;
            }
        }

        double mediaIdades = somaIdades / 10.0;
        double perc = (mais190 > 0) ? idade10a30e190 * 100.0 / mais190 : 0;

        System.out.printf("Média das idades: %.2f%n", mediaIdades);
        System.out.println("Peso >90kg e altura <1.50m: " + pesoAlturaCond);
        System.out.printf("%% entre 10-30 anos e >1.90m: %.2f%%%n", perc);
        sc.close();
    }
}
