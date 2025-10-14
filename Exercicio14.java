import java.util.*;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 15;

        int somaIdadeOtimo = 0, contOtimo = 0;
        int contRegular = 0;
        int contBom = 0;

        for (int i = 1; i <= total; i++) {
            System.out.print("Espectador " + i + " - Idade: ");
            int idade = sc.nextInt();
            System.out.print("Opinião (3=ótimo, 2=bom, 1=regular): ");
            int opin = sc.nextInt();

            if (opin == 3) { somaIdadeOtimo += idade; contOtimo++; }
            else if (opin == 2) contBom++;
            else if (opin == 1) contRegular++;
        }

        double mediaIdadeOtimo = (contOtimo>0)? (double)somaIdadeOtimo/contOtimo : 0.0;
        double percBom = (total>0)? (contBom * 100.0 / total) : 0.0;

        System.out.printf("Média das idades que responderam 'ótimo': %.2f%n", mediaIdadeOtimo);
        System.out.println("Quantidade que responderam 'regular': " + contRegular);
        System.out.printf("Percentual que responderam 'bom': %.2f%%%n", percBom);
        sc.close();
    }
}
