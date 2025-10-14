import java.util.*;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade, cont1 = 0, cont2 = 0, cont4 = 0, ruivosNaoAzuis = 0;
        double somaIdadesAltBaixa = 0;
        int contAltBaixa = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.print("Idade: ");
            idade = sc.nextInt();
            System.out.print("Peso: ");
            double peso = sc.nextDouble();
            System.out.print("Altura: ");
            double altura = sc.nextDouble();
            System.out.print("Cor dos olhos (A/P/V/C): ");
            char olhos = sc.next().toUpperCase().charAt(0);
            System.out.print("Cor dos cabelos (P/C/L/R): ");
            char cabelo = sc.next().toUpperCase().charAt(0);

            if (idade > 50 && peso < 60) cont1++;
            if (altura < 1.50) {
                somaIdadesAltBaixa += idade;
                contAltBaixa++;
            }
            if (olhos == 'A') cont2++;
            if (cabelo == 'R' && olhos != 'A') ruivosNaoAzuis++;
        }

        double mediaIdades = (contAltBaixa > 0) ? somaIdadesAltBaixa / contAltBaixa : 0;
        double percAzuis = cont2 * 100.0 / 6;

        System.out.println("Idade > 50 e peso < 60 kg: " + cont1);
        System.out.printf("Média das idades (<1,50 m): %.2f%n", mediaIdades);
        System.out.printf("%% de olhos azuis: %.2f%%%n", percAzuis);
        System.out.println("Ruivos sem olhos azuis: " + ruivosNaoAzuis);
        sc.close();
    }
}
